package it.polimi.ingsw.lb03.network.server;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.Player;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;
import it.polimi.ingsw.lb03.models.exceptions.ForbiddenCardPlacementException;
import it.polimi.ingsw.lb03.models.messages.ErrorSocketMessageType;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;
import it.polimi.ingsw.lb03.models.messages.toClient.*;
import it.polimi.ingsw.lb03.models.messages.toGameServer.AuthMessage;
import it.polimi.ingsw.lb03.models.messages.toGameServer.DrawCardMessage;
import it.polimi.ingsw.lb03.models.messages.toGameServer.PlaceCardMessage;
import it.polimi.ingsw.lb03.models.messages.toGameServer.SecretObjectiveSelectionMessage;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/**
 * Responsible for handling client connections to the game server.
 * This class is responsible for reading and writing messages to and from the client.
 */
public final class GameServerClientHandler extends SocketClientHandler {
    private final GameServer gameServer;
    private final Player player;
    private final int POINTS_TO_WIN = 20;

    // This creates a single-threaded executor that can schedule commands to execute periodically.
    private final ScheduledExecutorService pingSender = Executors.newSingleThreadScheduledExecutor();

    // The maximum time in milliseconds that the server waits for a PONG message from the client before considering it dead
    private static final int PONG_WAIT = 5000;
    // How often the server sends a PING message to the client, must be less than PONG_WAIT
    // The value is set to 90% of PONG_WAIT to allow for some network latency
    private static final double PING_INTERVAL = 0.9 * PONG_WAIT;

    private Instant lastPongReceivedTime = Instant.now();

    /**
     * Constructs a new GameServerClientHandler.
     *
     * @param socket     the socket connection to the client
     * @param gameServer the game server instance
     * @throws IOException if an I/O error occurs when creating the input and output streams
     */
    public GameServerClientHandler(Socket socket, GameServer gameServer) throws IOException {
        super(socket);
        this.gameServer = gameServer;
        this.player = new Player();
        // Timeout is used to make the read method throw a SocketTimeoutException if no data is read within the specified time
        // The client connection is kept alive by sending PING messages every PING_INTERVAL milliseconds and expecting a PONG in return
        // So if the timeout is reached it means the client may have not said anything for a while but may still be alive and respond to PINGs
        this.clientSocket.setSoTimeout(PONG_WAIT);
    }

    /**
     * The main run method for the thread. It continuously reads and handles messages from the client.
     */
    @Override
    public void run() {
        startPingSender();

        while (!Thread.currentThread().isInterrupted()) {
            try {
                SocketMessage message = read();
                if (message == null) {
                    break;
                }

                // Do not log PONG messages
                if (message.getType() != SocketMessageType.PONG) {
                    gameServer.getLogger().Debug("Received message from client: " + getIdentifier() + " " + message);
                }
                handleMessage(message);

            } catch (SocketTimeoutException e) {
                gameServer.getLogger().Debug("Client timed out: " + getIdentifier());
                if (!hasRespondedToPing()) {
                    gameServer.getLogger().Warn("Client is not alive: " + getIdentifier());
                    break;
                }
            }
        }

        this.close();
    }

    /**
     * Handles the received SocketMessage from client based on its type.
     *
     * @param message the received SocketMessage
     */
    private void handleMessage(SocketMessage message) {
        switch (message.getType()) {
            case PONG:
                lastPongReceivedTime = Instant.now();
                break;
            case AUTH:
                handleAuthMessage((AuthMessage) message);
                break;
            case PLACE_CARD:
                handlePlaceCardMessage((PlaceCardMessage) message);
                break;
            case DRAW_CARD:
                handleDrawCardMessage((DrawCardMessage) message);
                break;
            case SECRET_OBJECTIVE_SELECTION:
                handleSecretObjectiveSelectionMessage((SecretObjectiveSelectionMessage) message);
                break;
            default:
                gameServer.getLogger().Warn("Received unknown message type from client: " + getIdentifier() + " " + message);
        }

    }

    /**
     * Returns the player associated with this client.
     *
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    @Override
    public void close() {
        try {
            pingSender.shutdown();
            clientSocket.close();
            gameServer.getLogger().Info("Client connection closed " + getIdentifier());
            gameServer.removeClient(this);
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            gameServer.getLogger().Error("Unable to close client socket: " + getIdentifier() + " " + e.getMessage());
        }
    }

    @Override
    public String getIdentifier() {
        return player.getName() != null ? player.getName() : clientSocket.getRemoteSocketAddress().toString();
    }

    /**
     * Starts the ping sender, which sends a PING message to the client every PING_INTERVAL milliseconds.
     */
    private void startPingSender() {
        pingSender.scheduleAtFixedRate(() -> {
            try {
                send(new PingMessage());
            } catch (Exception e) {
                gameServer.getLogger().Error("Unable to send ping to client: " + getIdentifier() + " " + e.getMessage());
            }
        }, 0, (int) PING_INTERVAL, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    /**
     * Checks if the client is still alive.
     * A client is considered alive if it has sent a PONG within the last PING_INTERVAL milliseconds, plus a tolerance.
     *
     * @return true if the client is alive, false otherwise
     */
    public boolean hasRespondedToPing() {
        return Instant.now().toEpochMilli() - lastPongReceivedTime.toEpochMilli() < PONG_WAIT;
    }

    private void handleAuthMessage(AuthMessage message) {
        String name = message.getPlayerName();
        if (gameServer.isNameAlreadyTaken(name)) {
            gameServer.getLogger().Warn("Client name already taken: " + name);
            send(new ErrorMessage(ErrorSocketMessageType.NAME_ALREADY_TAKEN, "Name already taken"));
            close(); // Close the connection if the name is already taken
            return;
        }
        gameServer.getLogger().Info("Client authenticated: " + getIdentifier() + " as " + name);
        Thread.currentThread().setName("codex-client-handler_" + name);
        player.setName(name);

        // Notify all clients that a new player has joined
        gameServer.sendPresenceUpdate();

        // If the client successfully authenticated and the game is full, start the game
        if (gameServer.isGameFull()) {
            gameServer.getLogger().Info("Game is full, starting the game.");
            gameServer.startGame();
        }
    }

    private void handlePlaceCardMessage(PlaceCardMessage message) {
        gameServer.getLogger().Info("Client " + getIdentifier() + " placed card: " + message.getCard() + " at " + message.getPosition());
        try {
            player.getBoard().placeCard(message.getPosition(), message.getCard());
            gameServer.broadcast(new BoardUpdateMessage(player.getName(), message.getCard(), message.getPosition(), gameServer.getScores(false)));
            send(new CardPlacementAcceptedMessage(player.getBoard().getAvailablePositions().toArray(Vector2[]::new), player.getBoard().getItemsHeld(), player.getBoard().getPoints()));

            // Handling the start of the game where the turn change condition is the placement of the starter cards
            if (!gameServer.isStarted())
                gameServer.nextTurn();

            if (player.getBoard().getPoints() >= POINTS_TO_WIN) {
                gameServer.getLogger().Info("Player " + player.getName() + " has reached " + POINTS_TO_WIN + " points, starting the last round.");
                gameServer.startLastRound(player.getName());
            }
        } catch (ForbiddenCardPlacementException e) {
            gameServer.getLogger().Error("Unable to place card: " + e.getMessage());
            send(new ErrorMessage(ErrorSocketMessageType.INVALID_PLACEMENT, e.getMessage()));
        }
    }

    private void handleDrawCardMessage(DrawCardMessage message) {
        gameServer.getLogger().Info("Client " + getIdentifier() + " drew card: " + message.getCardIndex());
        ArrayList<PlayableCard> newDrawableCards = gameServer.getDeck().replaceDrawableCard(gameServer.getDrawableCards(), message.getCardIndex());
        gameServer.setDrawableCards(newDrawableCards);
        gameServer.broadcast(new DrawableCardsUpdateMessage(newDrawableCards));
        gameServer.nextTurn();
    }

    private void handleSecretObjectiveSelectionMessage(SecretObjectiveSelectionMessage message) {
        gameServer.getLogger().Info("Client " + getIdentifier() + " selected secret objective: " + message.getSecretObjective());
        player.chooseObjective(message.getSecretObjective());
    }
}