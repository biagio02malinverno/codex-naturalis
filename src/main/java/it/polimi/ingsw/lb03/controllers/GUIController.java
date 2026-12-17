package it.polimi.ingsw.lb03.controllers;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CircularCardPlacer;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.InfoTextAnimator;
import it.polimi.ingsw.lb03.GUI.components.javafx.errors.ErrorPopUp;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameScene.GameEndedPopUp;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameScene.ObjectiveSelectionPopUp;
import it.polimi.ingsw.lb03.GUI.components.javafx.gameScene.StarterCardSelectionPopUp;
import it.polimi.ingsw.lb03.GUI.gameManagers.DragManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.PanelManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import it.polimi.ingsw.lb03.GUI.scenes.instances.GameLobby;
import it.polimi.ingsw.lb03.GUI.scenes.instances.GameScene;
import it.polimi.ingsw.lb03.GUI.scenes.instances.GameSelectionMenu;
import it.polimi.ingsw.lb03.GUI.scenes.instances.MainMenu;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.Player;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.messages.toClient.*;
import it.polimi.ingsw.lb03.models.messages.toGameServer.PlaceCardMessage;
import it.polimi.ingsw.lb03.utils.Constants;
import it.polimi.ingsw.lb03.utils.Logger;
import javafx.application.Platform;

import java.util.*;
import java.util.stream.Collectors;

public class GUIController extends Controller {
    @Override
    public void handleScoresUpdate(HashMap<String, Integer> scores) {
        CustomScene activeScene = ScenesManager.getInstance().getActiveScene();

        if (activeScene instanceof GameScene)
            Platform.runLater(() -> ((GameScene) activeScene).updatePoints(scores));
        else
            Logger.log.Error("Active scene is not game scene");
    }

    @Override
    public void updateGameList(MatchInfo[] matchInfos) {
        CustomScene activeScene = ScenesManager.getInstance().getActiveScene();

        if (activeScene instanceof GameSelectionMenu)
            Platform.runLater(() -> ((GameSelectionMenu) ScenesManager.getInstance().getActiveScene()).updateGamesList(matchInfos));
        else
            Logger.log.Error("Active scene is not game selection menu");

    }

    @Override
    public void handleException(String errorMessage) {
        Platform.runLater(() -> {
            ScenesManager.getInstance().loadScene(new MainMenu());
            new ErrorPopUp(errorMessage);
        });
        closeSocket();
    }

    @Override
    public void joinGame(MatchInfo matchInfo) {
        if (connectToGame(matchInfo))
            Platform.runLater(() -> ScenesManager.getInstance().loadScene(new GameLobby()));
        else
            Platform.runLater(() -> new ErrorPopUp("Can't connect to the game"));
    }

    @Override
    public void handleNameAlreadyTaken() {
        Platform.runLater(() -> {
            ScenesManager.getInstance().loadScene(new MainMenu());
            new ErrorPopUp("Username already taken");
        });
        closeSocket();
    }

    @Override
    public void handlePresenceMessage(Player[] players, int maxPlayers) {
        CustomScene activeScene = ScenesManager.getInstance().getActiveScene();

        Store.getInstance().updateOtherPlayers(Arrays.stream(players).map(p -> p.getName()).collect(Collectors.toList()));

        if (activeScene instanceof GameLobby)
            Platform.runLater(() -> ((GameLobby) ScenesManager.getInstance().getActiveScene()).updatePlayerList(players, maxPlayers));
        else
            Logger.log.Error("Active scene is not game lobby");
    }

    @Override
    public void handleDisconnectionMessage(String username) {
        CustomScene activeScene = ScenesManager.getInstance().getActiveScene();
        if (activeScene instanceof GameLobby)
            Platform.runLater(() -> ((GameLobby) ScenesManager.getInstance().getActiveScene()).removePlayer(username));
        else if (activeScene instanceof GameScene) {
            Store.getInstance().getGameClient().close();
            Platform.runLater(() -> {
                ScenesManager.getInstance().loadScene(new GameSelectionMenu());
                new ErrorPopUp(username + " disconnected");
            });
        } else
            Logger.log.Error("Active scene is neither game lobby nor game scene");
    }

    @Override
    public void leaveLobby() {
        Store.getInstance().getGameClient().close();
        ScenesManager.getInstance().loadScene(new GameSelectionMenu());
    }

    @Override
    public void sendPlacedCardMessage(PlayableCardFace placedFace, Vector2 position) {
        Store.getInstance().getGameClient().send(new PlaceCardMessage(
                position.hadamardDiv(Constants.CARDS_CENTER_GAP),
                placedFace
        ));
    }

    @Override
    public void handleGameStart(GameStartedMessage gameStartedMessage) {
        Platform.runLater(() -> {
            ScenesManager.getInstance().loadScene(new GameScene());
            new StarterCardSelectionPopUp(gameStartedMessage.getStarterCard());
            new ObjectiveSelectionPopUp(gameStartedMessage.getChoosableObjectives().get(0), gameStartedMessage.getChoosableObjectives().get(1));
            PanelManager.getInstance().addGlobalObjectiveCards(gameStartedMessage.getGlobalObjectives());
            gameStartedMessage.getInitialHand().forEach(c -> DragManager.getInstance().addCardToHand(c));
        });
    }

    @Override
    public void handleCardPlacementAccepted(Vector2[] availablePositions, GameItemsCollection heldItems, int points) {
        if (DragManager.getInstance().isDragging())
            DragManager.getInstance().confirmCardPlacement();

        CustomScene activeScene = ScenesManager.getInstance().getActiveScene();

        TimeManager.getInstance().doLater(() -> {
            DragManager.getInstance().clearPlacers();

            Arrays.stream(availablePositions).forEach(position -> activeScene.instantiate(
                    new CircularCardPlacer(position.hadamardProd(Constants.CARDS_CENTER_GAP))
            ));
        });


        PanelManager.getInstance().updateStats(heldItems, points);
    }

    @Override
    public void updateDrawableCards(DrawableCardsUpdateMessage drawableCardsUpdateMessage) {
        Platform.runLater(() ->
                TimeManager.getInstance().doLater(() -> PanelManager.getInstance().updateDrawableCards(drawableCardsUpdateMessage.getDrawableCards()))
        );
    }

    @Override
    public void handleNextTurn(NextTurnMessage nextTurnMessage) {
        CustomScene activeScene = ScenesManager.getInstance().getActiveScene();

        if (activeScene instanceof GameScene)
            ((GameScene) activeScene).setTurn(nextTurnMessage.getPlayerName());
        else
            Logger.log.Error("Current scene is not game scene");

        if (nextTurnMessage.getPlayerName().equals(Store.getInstance().getUsername())) {
            Store.getInstance().setGameState(GameState.PLACING);

            Platform.runLater(() -> new InfoTextAnimator("Your Turn"));

        } else
            Platform.runLater(() -> new InfoTextAnimator(nextTurnMessage.getPlayerName() + "'s Turn"));
    }

    @Override
    public void undoCardPlacement(String reason) {
        DragManager.getInstance().undoCardPlacement();
        Platform.runLater(() -> {
            new ErrorPopUp(reason);
        });
    }

    @Override
    public void handleGameEnded(GameEndedMessage gameEndedMessage) {
        Store.getInstance().getAudio().playVictorySound();
        List<Map.Entry<String, Integer>> scores = new ArrayList<>(gameEndedMessage.getScores().entrySet());
        scores.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        Platform.runLater(() -> {
            new GameEndedPopUp(scores);
        });
    }

    @Override
    public void handleLastRound(LastRoundMessage lastRoundMessage) {
        Platform.runLater(() ->
                new InfoTextAnimator("Last Round")
        );
    }
}
