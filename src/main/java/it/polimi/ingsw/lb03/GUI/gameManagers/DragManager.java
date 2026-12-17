package it.polimi.ingsw.lb03.GUI.gameManagers;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CardGameObject;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.CameraDragPlaneUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.PlaceableCardUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CircularCardPlacer;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.HandDisplayerUI;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import it.polimi.ingsw.lb03.controllers.GameState;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;

import java.util.Stack;

/**
 * Static class for managing card dragging and placing
 **/
public final class DragManager {
    private static DragManager instance;

    private HandDisplayerUI hand;

    /**
     * Card dragged currently being dragged, null if none
     **/
    private PlaceableCardUI currentlyDraggedPlaceableCard;
    private CameraDragPlaneUI gamePlane;

    /**
     * List of card placers instantiated in the scene
     **/
    private final Stack<CircularCardPlacer> placerList = new Stack<>();

    private boolean wasHoveringPlacer = false;

    private CircularCardPlacer selectedPlacer = null;


    public static DragManager getInstance() {
        if (instance == null)
            instance = new DragManager();
        return instance;
    }

    public static void reset() {
        instance = null;
    }


    /**
     * sets the HandDisplayerUI for the DragManager
     **/
    public void setHand(HandDisplayerUI hand) {
        this.hand = hand;
    }

    public HandDisplayerUI getHand() {
        return hand;
    }

    /**
     * sets the CameraDragPlaneUI for the DragManager
     **/
    public void setGamePlane(CameraDragPlaneUI plane) {
        gamePlane = plane;
    }

    /**
     * @return the CameraDragPlaneUI used by the DragManager
     **/
    public CameraDragPlaneUI getGamePlane() {
        return gamePlane;
    }


    /**
     * adds the given CircularCardPlacer to the placers list
     **/
    public void addPlacer(CircularCardPlacer placer) {
        placerList.add(placer);
    }

    /**
     * removes the given CircularCardPlacer from the placers list
     **/
    public void removePlacer(CircularCardPlacer placer) {
        placerList.remove(placer);
    }

    public void clearPlacers() {
        CustomScene scene = ScenesManager.getInstance().getActiveScene();
        while (!placerList.isEmpty())
            scene.destroy(placerList.pop());
    }


    /**
     * @return true iff a cardDragged is currently being dragged
     **/
    public boolean isDragging() {
        return currentlyDraggedPlaceableCard != null;
    }


    public void handleDraggerPressed(PlaceableCardUI placeableCardUI) {
        currentlyDraggedPlaceableCard = placeableCardUI;
        hand.removePlaceableCard(placeableCardUI);
    }

    /**
     * handles the release of a card dragger, placing the card if correctly positioned
     **/
    public void handleDraggerReleased() {
        PlaceableCardUI cardToPlace = currentlyDraggedPlaceableCard;

        for (CircularCardPlacer placer : placerList) {
            //Check if the card can be placed
            if (canCardBePlaced(cardToPlace, placer)) {
                if (Store.getInstance().isGoofy()) {
                    if (cardToPlace.getCardGameObject().getCard().getFrontside().getResourceType() == CardItem.ANIMAL) {
                        Store.getInstance().getAudio().playAnimalSound();
                    } else if (cardToPlace.getCardGameObject().getCard().getFrontside().getResourceType() == CardItem.PLANT) {
                        Store.getInstance().getAudio().playPlantSound();
                    } else {
                        Store.getInstance().getAudio().playItemCollectedSound();
                    }
                } else {
                    Store.getInstance().getAudio().playItemCollectedSound();
                }

                //place the card
                Store.getInstance().getController().sendPlacedCardMessage(
                        cardToPlace.getCardGameObject().getCard().getActiveFace(),
                        placer.getTransform().getWorldPosition()
                );

                selectedPlacer = placer;
                cardToPlace.setPosition(placer.getTransform().getScreenPosition());
                return;
            }

            Store.getInstance().getAudio().playButtonPressedSound();
        }

        //if the card can't be placed it's added back to the hand
        hand.addPlaceableCard(cardToPlace);
        currentlyDraggedPlaceableCard = null;
    }

    public void confirmCardPlacement() {
        Store.getInstance().setGameState(GameState.DRAWING);

        ScenesManager.getInstance().Destroy(currentlyDraggedPlaceableCard);
        ScenesManager.getInstance().Destroy(selectedPlacer);
        currentlyDraggedPlaceableCard = null;

        Store.getInstance().setGameState(GameState.DRAWING);
    }

    public void undoCardPlacement() {
        hand.addPlaceableCard(currentlyDraggedPlaceableCard);
        currentlyDraggedPlaceableCard = null;
    }

    /**
     * checks if the given dragger is hovering a placer and snaps it in place if true
     *
     * @return true iff the given card placer is hovering a plcer
     **/
    public boolean isHoveringAPlacer(PlaceableCardUI dragger) {
        if (placerList.isEmpty())
            wasHoveringPlacer = false;

        for (CircularCardPlacer placer : placerList) {
            if (!wasHoveringPlacer && canCardBePlaced(dragger, placer)) {
                dragger.setPosition(placer.getTransform().getScreenPosition());
                dragger.refreshDynamics();
                wasHoveringPlacer = true;
            } else if (wasHoveringPlacer && !canCardBePlaced(dragger, placer)) {
                wasHoveringPlacer = false;
            }
        }

        return wasHoveringPlacer;
    }

    /**
     * returns true if the given cardDragger can place the card inside the given card placer
     **/
    private boolean canCardBePlaced(PlaceableCardUI cardDraggerToPlace, CircularCardPlacer placer) {
        return placer.isInsideCollider(InputManager.getInstance().getMousePositionThisFrame())
                && gamePlane.isInsideCollider(placer.getTransform().getScreenPosition())
                && placer.isInsideCollider(cardDraggerToPlace.getTransform().getScreenPosition());
    }

    public void addCardToHand(PlayableCard card) {
        hand.addPlaceableCard(new CardGameObject(card));
    }
}
