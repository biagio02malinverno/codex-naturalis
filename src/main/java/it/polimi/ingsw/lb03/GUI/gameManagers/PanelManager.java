package it.polimi.ingsw.lb03.GUI.gameManagers;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CardGameObject;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.DrawableCardUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.HandDisplayerUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.PlaceableCardUI;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.DrawableCardContainer;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ObjectiveCardContainer;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.StatsContainer;
import it.polimi.ingsw.lb03.controllers.GameState;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;
import javafx.scene.image.Image;

import java.util.List;
import java.util.stream.Collectors;

public class PanelManager {
    private static PanelManager instance;

    private DrawableCardContainer drawableCardContainer;
    private ObjectiveCardContainer objectiveCardContainer;
    public StatsContainer statsContainer;
    private HandDisplayerUI hand;
    private PlaceableCardUI placeableCardUI;
    private DrawableCardUI currentlyDraggedDrawableCard = null;
    private int draggedCardPosition = -1;
    private boolean wasHovering = false;
    private boolean isPanelOpened = false;


    public static PanelManager getInstance() {
        if (instance == null)
            instance = new PanelManager();
        return instance;
    }

    public static void reset() {
        instance = null;
    }

    public boolean isPanelOpened() {
        return isPanelOpened;
    }

    public void setIsPanelOpened(boolean isPanelOpened) {
        this.isPanelOpened = isPanelOpened;
    }


    public void setDrawableCardContainer(DrawableCardContainer drawableCardContainer) {
        this.drawableCardContainer = drawableCardContainer;
    }

    public void setObjectiveCardContainer(ObjectiveCardContainer objectiveCardContainer) {
        this.objectiveCardContainer = objectiveCardContainer;
    }

    public void setStatsContainer(StatsContainer statsContainer) {
        this.statsContainer = statsContainer;
    }

    public void setHand(HandDisplayerUI hand) {
        this.hand = hand;
    }

    public void addGlobalObjectiveCards(List<ObjectiveCard> objectiveCards) {
        objectiveCardContainer.addObjectiveCard(ImageLoader.load(objectiveCards.get(0).getFrontImagePath()), 0);
        objectiveCardContainer.addObjectiveCard(ImageLoader.load(objectiveCards.get(1).getFrontImagePath()), 1);
    }

    public void addSecretObjectiveCard(Image sprite) {
        objectiveCardContainer.addObjectiveCard(sprite, 2);
    }

    public void handleDragStart(DrawableCardUI drawableCard) {
        currentlyDraggedDrawableCard = drawableCard;
        draggedCardPosition = drawableCardContainer.removeDrawableCard(drawableCard);

        placeableCardUI = new PlaceableCardUI(drawableCard.getCard());
        ScenesManager.getInstance().getActiveScene().instantiate(placeableCardUI);
        placeableCardUI.setActive(false);
    }

    public void handleDragEnd() {
        if (!wasHovering) {
            Store.getInstance().getAudio().playButtonPressedSound();
            drawableCardContainer.addDrawableCard(currentlyDraggedDrawableCard, draggedCardPosition);
            ScenesManager.getInstance().getActiveScene().destroy(placeableCardUI);
        } else {
            Store.getInstance().getAudio().playCardDealtSound();
            int pos = hand.removePlaceholder();

            placeableCardUI.setActive(true);
            hand.addPlaceableCard(pos, placeableCardUI);

            if (draggedCardPosition == 0 || draggedCardPosition == 3)
                placeableCardUI.flip();

            ScenesManager.getInstance().getActiveScene().destroy(currentlyDraggedDrawableCard);

            Store.getInstance().getController().drawCard(draggedCardPosition);

            Store.getInstance().setGameState(GameState.WAITING);
        }
        cleanup();
    }

    private void cleanup() {
        currentlyDraggedDrawableCard = null;
        placeableCardUI = null;
        wasHovering = false;
        draggedCardPosition = -1;
    }

    public void prioritizeRendering() {
        if (currentlyDraggedDrawableCard != null)
            ScenesManager.getInstance().getActiveScene().renderAsLast(currentlyDraggedDrawableCard);
    }

    public void checkHovering() {
        boolean isHoveringHand = hand.isInsideCollider(currentlyDraggedDrawableCard.getTransform().getScreenPosition())
                && hand.isInsideCollider(InputManager.getInstance().getMousePositionThisFrame());

        if (wasHovering)
            hand.updatePlaceholderPosition(currentlyDraggedDrawableCard.getTransform().getScreenPosition());

        if (!wasHovering && !isPanelOpened && isHoveringHand) {
            wasHovering = true;
            hand.addPlaceholder(currentlyDraggedDrawableCard.getTransform().getScreenPosition());
        } else if (wasHovering && (isPanelOpened || !isHoveringHand)) {
            wasHovering = false;
            hand.removePlaceholder();
        }
    }

    public void updateDrawableCards(List<PlayableCard> cards) {
        drawableCardContainer.clearDrawableCards();
        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i) == null) {
                // No Card
                continue;
            }
            if (i == 0 || i == 3) {
                // Covered cards
                cards.get(i).setActiveFace(cards.get(i).getBackside());
            } else {
                // Uncovered cards
                cards.get(i).setActiveFace(cards.get(i).getFrontside());
            }
        }
        List<CardGameObject> cardObjects = cards.stream().map(CardGameObject::new).collect(Collectors.toList());
        drawableCardContainer.addDrawableCard(cardObjects);
    }

    public void updateStats(GameItemsCollection items, int points) {
        statsContainer.updateStats(items, points);
    }

    public boolean isDragging() {
        return currentlyDraggedDrawableCard != null;
    }
}
