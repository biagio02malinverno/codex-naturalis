package it.polimi.ingsw.lb03.network.client;

import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.toClient.*;
import it.polimi.ingsw.lb03.models.messages.toGameServer.PongMessage;
import it.polimi.ingsw.lb03.utils.Logger;

import java.io.IOException;

public final class GameServerClient extends SocketClient {
    public GameServerClient(String serverUrl, int port) throws IOException {
        super(serverUrl, port);
    }

    @Override
    protected void handleMessage(SocketMessage message) {
        switch (message.getType()) {
            case PING -> send(new PongMessage());
            case PRESENCE -> {
                PresenceMessage presenceMessage = (PresenceMessage) message;
                Store.getInstance().getController().handlePresenceMessage(presenceMessage.getPlayers(), presenceMessage.getMaxPlayers());
            }
            case DISCONNECTION -> {
                DisconnectionMessage disconnectionMessage = (DisconnectionMessage) message;
                Store.getInstance().getController().handleDisconnectionMessage(disconnectionMessage.getPlayerName());
            }
            case GAME_STARTED -> {
                GameStartedMessage gameStartedMessage = (GameStartedMessage) message;
                Store.getInstance().getController().handleGameStart(gameStartedMessage);
            }
            case CARD_PLACEMENT_ACCEPTED -> {
                CardPlacementAcceptedMessage cardPlacementAcceptedMessage = (CardPlacementAcceptedMessage) message;
                Store.getInstance().getController().handleCardPlacementAccepted(cardPlacementAcceptedMessage.getAvailablePositions(), cardPlacementAcceptedMessage.getGameItemsCollection(), cardPlacementAcceptedMessage.getPoints());
            }
            case NEXT_TURN -> {
                NextTurnMessage nextTurnMessage = (NextTurnMessage) message;
                Store.getInstance().getController().handleNextTurn(nextTurnMessage);
            }
            case BOARD_UPDATE -> {
                BoardUpdateMessage boardUpdateMessage = (BoardUpdateMessage) message;
                Store.getInstance().getController().handleScoresUpdate(boardUpdateMessage.getScores());
            }
            case GAME_ENDED -> {
                GameEndedMessage gameEndedMessage = (GameEndedMessage) message;
                Store.getInstance().getController().handleGameEnded(gameEndedMessage);
            }
            case DRAWABLE_CARDS_UPDATE -> {
                DrawableCardsUpdateMessage drawableCardsUpdateMessage = (DrawableCardsUpdateMessage) message;
                Store.getInstance().getController().updateDrawableCards(drawableCardsUpdateMessage);
            }
            case ERROR -> {
                handleErrorMessage((ErrorMessage) message);
            }
            case LAST_ROUND -> {
                LastRoundMessage lastRoundMessage = (LastRoundMessage) message;
                Store.getInstance().getController().handleLastRound(lastRoundMessage);
            }
            default -> Logger.log.Error("Received message of unknown type: " + message.getType());
        }
    }

    private void handleErrorMessage(ErrorMessage errorMessage) {
        switch (errorMessage.getErrorType()) {
            case NAME_ALREADY_TAKEN -> {
                Store.getInstance().getController().handleNameAlreadyTaken();
                Logger.log.Warn("Name already taken: " + errorMessage);
            }
            case INVALID_PLACEMENT -> {
                Store.getInstance().getController().undoCardPlacement(errorMessage.getMessage());
                Logger.log.Warn("Invalid placement: " + errorMessage);
            }
            default -> Logger.log.Error("Received error message of unknown type: " + errorMessage.getErrorType());
        }
    }
}
