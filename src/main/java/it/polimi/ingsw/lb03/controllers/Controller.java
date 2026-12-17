package it.polimi.ingsw.lb03.controllers;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.Player;
import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.messages.toClient.*;
import it.polimi.ingsw.lb03.models.messages.toGameServer.AuthMessage;
import it.polimi.ingsw.lb03.models.messages.toGameServer.DrawCardMessage;
import it.polimi.ingsw.lb03.models.messages.toGameServer.SecretObjectiveSelectionMessage;
import it.polimi.ingsw.lb03.models.messages.toServerHub.NewGameMessage;
import it.polimi.ingsw.lb03.network.client.GameServerClient;
import it.polimi.ingsw.lb03.network.client.ServerHubClient;
import it.polimi.ingsw.lb03.network.client.SocketClient;
import it.polimi.ingsw.lb03.utils.Logger;

import java.io.IOException;
import java.util.HashMap;

public abstract class Controller {

    /**
     * Update the scores of the players in the game
     */
    public abstract void handleScoresUpdate(HashMap<String, Integer> scores);

    /**
     * Update the list of games in the lobby
     *
     * @param matchInfos The list of games in the lobby
     */
    public abstract void updateGameList(MatchInfo[] matchInfos);

    /**
     * Create a new game by sending a message to the server hub
     *
     * @param playersCount The number of players required to start the game
     */
    public void createNewGame(int playersCount) {
        Store.getInstance().getGameClient().send(new NewGameMessage(playersCount, Store.getInstance().getUsername()));
    }

    /**
     * This method is called when an exception occurs in the socket client.
     * Inheritors can override it to handle the exception in different ways.
     */
    public abstract void handleException(String errorMessage);


    /**
     * This method is called when trying to join a game. Inheritors should implement it
     * by calling connectToGame and adding the logic needed to handle the connection result
     */
    public abstract void joinGame(MatchInfo matchInfo);


    /**
     * Closes the current connection and connects to the requested game server
     *
     * @return true if connected successfully
     */
    protected boolean connectToGame(MatchInfo matchInfo) {
        Store.getInstance().getGameClient().close();
        Logger.log.Debug("Connecting to game: " + matchInfo);
        SocketClient gameServeClient = null;
        try {
            gameServeClient = new GameServerClient(Store.getInstance().getServerUrl(), matchInfo.getPort());
            gameServeClient.start();
            // Authenticate with the server
            gameServeClient.send(new AuthMessage(Store.getInstance().getUsername()));
            Store.getInstance().setGameClient(gameServeClient);
            Logger.log.Info("Successfully connected to game: " + matchInfo.getName());
            return true;
        } catch (IOException e) {
            Logger.log.Error("Cannot connect to game because of: " + e.getMessage());
            return false;
        }
    }

    /**
     * Connect to the server hub and sets the socket client in the store to be a connection to the server hub
     *
     * @return true if connected successfully false otherwise
     */
    public boolean connectToServerHub() {
        try {
            Logger.log.Info("Connection to server hub at: " + Store.getInstance().getServerUrl() + ":8080");
            SocketClient serverHubClient = new ServerHubClient();
            serverHubClient.start();
            Store.getInstance().setGameClient(serverHubClient);
            return true;
        } catch (IOException e) {
            handleException("Can't connect to server");
            Logger.log.Error("Error connecting to server: " + e.getMessage());
            return false;
        }
    }

    /**
     * This method is called when the server sends a message that the name is already taken
     */
    public abstract void handleNameAlreadyTaken();

    public void closeSocket() {
        if (Store.getInstance().getGameClient() != null)
            Store.getInstance().getGameClient().close();
    }

    /**
     * This method is called when the server sends a message that a player has joined the lobby
     *
     * @param players    The list of players in the lobby
     * @param maxPlayers The maximum number of players in the lobby
     */
    public abstract void handlePresenceMessage(Player[] players, int maxPlayers);

    /**
     * This method is called when the server sends a message that a player has disconnected
     *
     * @param username The name of the player that disconnected
     */
    public abstract void handleDisconnectionMessage(String username);

    public abstract void leaveLobby();

    public void chooseSecretObjective(ObjectiveCard secretObjectiveCard) {
        Store.getInstance().getGameClient().send(new SecretObjectiveSelectionMessage(secretObjectiveCard));
    }

    /**
     * Draw a card from the deck
     *
     * @param cardIndex The index of the card to draw (0 to 6)
     */
    public void drawCard(int cardIndex) {
        Store.getInstance().getGameClient().send(new DrawCardMessage(cardIndex));
    }

    public abstract void sendPlacedCardMessage(PlayableCardFace placedFace, Vector2 position);

    public void sendCardDrawnMessage(int drawnCardIndex) {
        Store.getInstance().getGameClient().send(new DrawCardMessage(drawnCardIndex));
    }

    public abstract void handleGameStart(GameStartedMessage gameStartedMessage);

    /**
     * This method is called when the server sends a message that a card placement was accepted
     */
    public abstract void handleCardPlacementAccepted(Vector2[] availablePositions, GameItemsCollection heldItems, int points);

    /**
     * Update the list of drawable cards
     */
    public abstract void updateDrawableCards(DrawableCardsUpdateMessage drawableCardsUpdateMessage);

    /**
     * Called when the server notifies that the next turn has started
     */
    public abstract void handleNextTurn(NextTurnMessage nextTurnMessage);

    /**
     * When the server sends an error message because of an invalid card placement, this method is called
     *
     * @param reason The reason why the card placement was invalid
     */
    public abstract void undoCardPlacement(String reason);

    /**
     * Called when the server notifies that the game has ended
     */
    public abstract void handleGameEnded(GameEndedMessage gameEndedMessage);

    /**
     * Called when the server notifies that the last round has started
     */
    public abstract void handleLastRound(LastRoundMessage lastRoundMessage);
}
