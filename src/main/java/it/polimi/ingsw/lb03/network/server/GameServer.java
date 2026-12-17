package it.polimi.ingsw.lb03.network.server;

import it.polimi.ingsw.lb03.models.Deck;
import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.Player;
import it.polimi.ingsw.lb03.models.ServerGameStatus;
import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;
import it.polimi.ingsw.lb03.models.cards.playable.StarterCard;
import it.polimi.ingsw.lb03.models.messages.toClient.*;
import it.polimi.ingsw.lb03.utils.Logger;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

public final class GameServer extends MultiClientSocketServer<GameServerClientHandler> {
    private final ServersHub serversHub;
    private ServerGameStatus serverGameStatus = ServerGameStatus.WAITING;
    private ArrayList<PlayableCard> drawableCards;
    private final ArrayList<ObjectiveCard> globalObjectives;
    private final Deck deck = new Deck();
    private final Logger logger;
    private final String name;
    private final int maxPlayers;
    private ServerSocket serverSocket;
    private final TurnIterator turnIterator = new TurnIterator();
    private String firstPlayer;

    public GameServer(ServersHub serversHub, int maxPlayers, String ownerUsername) {
        this.serversHub = serversHub;
        this.maxPlayers = maxPlayers;
        this.drawableCards = deck.listDrawableCards();
        this.globalObjectives = deck.drawObjectiveCards(2);
        this.name = ownerUsername + "'s game";
        this.logger = new Logger(this.name);
        try {
            // By passing 0 as the port, the system will assign an available port
            serverSocket = new ServerSocket(0);
        } catch (IOException e) {
            // Probably port already in use
            getLogger().Error(e.getMessage());
        }
    }

    @Override
    public void run() {
        getLogger().Info("Server started on port " + serverSocket.getLocalPort());

        while (!serverSocket.isClosed() && !Thread.currentThread().isInterrupted()) {
            try {
                Socket socket = serverSocket.accept();
                String name = socket.getRemoteSocketAddress().toString().substring(1);
                if (isGameFull()) {
                    getLogger().Warn("Game is full, rejecting connection from " + name);
                    socket.close();
                    continue;
                }
                getLogger().Info("Client connected: " + name);

                // Create a new handler for the client and start it
                GameServerClientHandler handler = new GameServerClientHandler(socket, this);
                // `.getRemoteSocketAddress()` returns the address in the format `/address:port` so we remove the `/` at the start
                handler.setName("codex-client-handler_" + name);
                handler.start();

                // Add the client to the list of connected clients
                clients.add(handler);
            } catch (IOException e) {
                // Server socket closed
                getLogger().Error(e.getMessage());
                break;
            }
        }

        getLogger().Warn("Server stopped.");
        close();
    }

    /**
     * @return true if the game is full, false otherwise
     */
    public boolean isGameFull() {
        return clients.size() >= maxPlayers;
    }

    /**
     * @param name the name to check
     * @return true if the name is already taken, false otherwise
     */
    public boolean isNameAlreadyTaken(String name) {
        return clients.stream().filter(c -> c.getPlayer().getName() != null).anyMatch(c -> c.getPlayer().getName().equals(name));
    }

    @Override
    public void close() {
        try {
            serverSocket.close();
            // If the server socket is closed, close all client sockets
            clients.forEach(GameServerClientHandler::close);
        } catch (IOException e) {
            getLogger().Error(e.getMessage());
        }
    }

    @Override
    public void removeClient(GameServerClientHandler client) {
        boolean removed = clients.remove(client);
        // There are no clients left, remove the game from the server hub
        if (clients.isEmpty()) {
            getLogger().Info("No clients left, removing the game server.");
            serversHub.removeGameServer(this);
            return;
        }

        if (removed && serverGameStatus != ServerGameStatus.FINISHED) {
            broadcast(new DisconnectionMessage(client.getPlayer().getName()));
        }
    }


    /**
     * An iterator that iterates over the connected clients in order.
     * When the end of the list is reached, it starts again from the beginning.
     */
    private class TurnIterator implements Iterator<GameServerClientHandler> {
        int i = 0;

        @Override
        public boolean hasNext() {
            return true;
        }

        @Override
        public GameServerClientHandler next() {
            i++;
            if (i < clients.size())
                return null;

            return clients.get(i % clients.size());
        }

        /**
         * Checks if every player has had their first turn
         */
        public boolean isStarted() {
            return i >= clients.size();
        }
    }

    /**
     * @return an array of players in the game
     */
    public Player[] getPlayers() {
        return clients.stream().map(GameServerClientHandler::getPlayer).toArray(Player[]::new);
    }

    /**
     * @return the name of the game
     */
    public String getGameServerName() {
        return this.name;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    /**
     * Advances the turn to the next player.
     */
    public void nextTurn() {
        GameServerClientHandler nextClient = turnIterator.next();
        if (nextClient == null) {
            getLogger().Info("Collecting starter cards");
            return;
        }

        String name = nextClient.getPlayer().getName();
        getLogger().Info(name + " is the next player.");

        // We completed the last round, end the game, the last round finishes when the first player plays again
        if (serverGameStatus == ServerGameStatus.LAST_ROUND && name.equals(firstPlayer)) {
            endGame();
            return;
        }

        broadcast(new NextTurnMessage(name));
    }

    public boolean isStarted() {
        return turnIterator.isStarted();
    }

    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    /**
     * @return the match info, containing the name, players, max players, address and port
     */
    public MatchInfo getMatchInfo() {
        return new MatchInfo(
                this.getGameServerName(),
                this.getPlayers(),
                this.getMaxPlayers(),
                this.getServerSocket().getLocalPort()
        );
    }

    public Logger getLogger() {
        return logger;
    }

    /**
     * Sends a presence update to all clients, it means that the list of players has changed
     * We also update the list of game servers in the server hub to notify all clients of the number of players in the game
     */
    public void sendPresenceUpdate() {
        broadcast(new PresenceMessage(getPlayers(), maxPlayers));
        serversHub.sendMatchesListBroadcast();
    }

    /**
     * Starts the game, sending the initial cards to the players
     * Also notifies the clients of the drawable cards
     */
    public void startGame() {
        // Start the game
        this.serverGameStatus = ServerGameStatus.RUNNING;

        // Shuffle the clients list to randomize the order of the players
        Collections.shuffle(clients);
        getLogger().Debug("Turn rotation: " + clients.stream().map(c -> c.getPlayer().getName()).reduce("", (a, b) -> a + "->" + b));
        // We need to know who started the game to know when the last round ends
        firstPlayer = clients.getFirst().getPlayer().getName();

        // Not using broadcast because the message content is different for each player
        for (GameServerClientHandler client : clients) {
            ArrayList<ObjectiveCard> choosableObjectives = deck.drawObjectiveCards(2);
            client.getPlayer().setChoosableObjectives(choosableObjectives);
            ArrayList<PlayableCard> initialHand = deck.drawInitialHand();
            StarterCard starterCard = deck.drawStarterCard();

            client.send(new GameStartedMessage(globalObjectives, choosableObjectives, initialHand, starterCard));
        }

        // Notify all the clients of the drawable cards
        broadcast(new DrawableCardsUpdateMessage(drawableCards));
    }

    /**
     * Starts the last round of the game
     *
     * @param startedBy the player that started the last round
     */
    public void startLastRound(String startedBy) {
        if (this.serverGameStatus == ServerGameStatus.LAST_ROUND)
            return;

        this.serverGameStatus = ServerGameStatus.LAST_ROUND;
        getLogger().Info("Last round started by " + startedBy + ", the game will end when " + firstPlayer + " plays again");
        broadcast(new LastRoundMessage(startedBy));
    }

    /**
     * @param withObjectives if true, the scores will include the points from the objectives
     * @return the scores of the players
     */
    public HashMap<String, Integer> getScores(Boolean withObjectives) {
        HashMap<String, Integer> scores = new HashMap<>();
        for (GameServerClientHandler client : clients) {
            int totalPoints = 0;
            totalPoints += client.getPlayer().getBoard().getPoints(); // Add Board Points
            if (withObjectives) {
                totalPoints += globalObjectives.stream().mapToInt(o -> o.getPoints(client.getPlayer().getBoard())).sum(); // Add Global Objectives Points
                totalPoints += client.getPlayer().getSecretObjective().getPoints(client.getPlayer().getBoard()); // Add Secret Objective Points
            }

            scores.put(client.getPlayer().getName(), totalPoints);
        }
        return scores;
    }

    /**
     * Ends the game, calculating the scores and sending them to the clients
     */
    private void endGame() {
        this.serverGameStatus = ServerGameStatus.FINISHED;
        broadcast(new GameEndedMessage(getScores(true)));
    }

    public ArrayList<PlayableCard> getDrawableCards() {
        return drawableCards;
    }

    public void setDrawableCards(ArrayList<PlayableCard> drawableCards) {
        this.drawableCards = drawableCards;
    }

    public Deck getDeck() {
        return deck;
    }
}

