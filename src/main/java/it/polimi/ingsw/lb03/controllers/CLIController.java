package it.polimi.ingsw.lb03.controllers;

import it.polimi.ingsw.lb03.CLI.CLIScene;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.Player;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.messages.toClient.*;
import it.polimi.ingsw.lb03.models.messages.toGameServer.PlaceCardMessage;
import it.polimi.ingsw.lb03.utils.Logger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CLIController extends Controller {

    @Override
    public void updateGameList(MatchInfo[] matchInfos) {
        Store.getInstance().getCli().setGameList(matchInfos);
        if (Store.getInstance().getCli().getCurrentScene() == CLIScene.GAME_LIST)
            Store.getInstance().getCli().showActiveGames();
    }

    @Override
    public void joinGame(MatchInfo matchInfo) {
        connectToGame(matchInfo);
    }

    @Override
    public void handleNameAlreadyTaken() {
        Store.getInstance().getCli().addTask(() -> Store.getInstance().getCli().nameAlreadyTaken());
    }

    @Override
    public void handlePresenceMessage(Player[] players, int maxPlayers) {
        if (Store.getInstance().getCli().getCurrentScene() == CLIScene.LOBBY) {
            Store.getInstance().getCli().setLobbyPlayers(players);
            Store.getInstance().getCli().setLobbyMaxPlayers(maxPlayers);
            Store.getInstance().getCli().showPresence();
        }
    }

    @Override
    public void handleDisconnectionMessage(String username) {
        Store.getInstance().getCli().stopReading();
        if (Store.getInstance().getCli().getCurrentScene() == CLIScene.LOBBY) {
            Store.getInstance().getCli().removePlayerFromLobby(username);
            Store.getInstance().getCli().showPresence();
        } else if (Store.getInstance().getCli().getCurrentScene() == CLIScene.GAME) {
            Store.getInstance().getCli().clearConsole();
            Store.getInstance().getCli().printError("The game has been interrupted because " + username + " has disconnected.");
            Store.getInstance().getCli().addTask(() -> Store.getInstance().getCli().login());
            closeSocket();
        } else {
            Logger.log.Error("Active scene is neither game lobby nor game scene");
        }
    }

    @Override
    public void leaveLobby() {
        Store.getInstance().getGameClient().close();
    }

    @Override
    public void sendPlacedCardMessage(PlayableCardFace placedFace, Vector2 position) {
        Store.getInstance().getGameClient().send(new PlaceCardMessage(position, placedFace));
    }

    @Override
    public void handleGameStart(GameStartedMessage gameStartedMessage) {
        Store.getInstance().getCli().addTask(() ->
                Store.getInstance().getCli().gameSetup(gameStartedMessage.getStarterCard(), gameStartedMessage.getInitialHand(), gameStartedMessage.getGlobalObjectives(), gameStartedMessage.getChoosableObjectives())
        );
        Store.getInstance().setGameState(GameState.WAITING);
    }

    @Override
    public void handleCardPlacementAccepted(Vector2[] availablePositions, GameItemsCollection heldItems, int points) {
        Store.getInstance().getCli().getCliBoard().updateAvailablePositions(availablePositions);
        Store.getInstance().getCli().getItemsOwned().add(heldItems);
        Store.getInstance().getCli().setPoints(points);
        Store.getInstance().getCli().addTask(() -> Store.getInstance().getCli().placementAccepted());
    }

    @Override
    public void updateDrawableCards(DrawableCardsUpdateMessage drawableCardsUpdateMessage) {
        Store.getInstance().getCli().setDrawableCards(drawableCardsUpdateMessage.getDrawableCards());
    }

    @Override
    public void handleNextTurn(NextTurnMessage nextTurnMessage) {
        if (nextTurnMessage.getPlayerName().equals(Store.getInstance().getUsername())) {
            Store.getInstance().setGameState(GameState.PLACING);
            Store.getInstance().getCli().addTask(() -> Store.getInstance().getCli().yourTurnLoop());
        } else {
            Store.getInstance().setGameState(GameState.WAITING);
            Store.getInstance().getCli().addTask(() -> Store.getInstance().getCli().nextTurn(nextTurnMessage.getPlayerName()));
        }
    }

    @Override
    public void undoCardPlacement(String reason) {
        Store.getInstance().getCli().undoPlacement();
    }

    @Override
    public void handleException(String message) {
        Store.getInstance().getCli().stopReading();
        Store.getInstance().getCli().printError(message);
        closeSocket();
        Store.getInstance().getCli().addTask(() -> Store.getInstance().getCli().login());
    }

    @Override
    public void handleLastRound(LastRoundMessage lastRoundMessage) {
        Store.getInstance().getCli().addTask(() -> Store.getInstance().getCli().lastRound(lastRoundMessage.getStartedBy()));
    }

    @Override
    public void handleGameEnded(GameEndedMessage gameEndedMessage) {
        List<Map.Entry<String, Integer>> scores = new ArrayList<>(gameEndedMessage.getScores().entrySet());
        scores.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        Store.getInstance().getCli().gameEnded(scores);
    }

    @Override
    public void handleScoresUpdate(HashMap<String, Integer> scores) {
        Store.getInstance().getCli().setScores(scores);
    }
}
