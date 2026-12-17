package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CardGameObject;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.gameManagers.DragManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.PanelManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.ScreenPercentageTransform;
import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
import java.util.List;

public class HandDisplayerUI extends GameUI {
    /**
     * list of draggers displayed in hand
     **/
    private final List<HoldableUI> heldObjs = new ArrayList<>(3);
    private final Vector2 marginInPanelPercentage;
    private CardPlaceholderUI placeholder = null;
    private float xMax, xMin;


    /**
     * @param positionInScreenPercentage position of the panel expressed in screen percentage
     * @param sizeInScreenPercentage     size of the panel expressed in screen percentage
     * @param marginInPanelPercentage    percentage of the panel left empty as margin for the card
     **/
    public HandDisplayerUI(Vector2 positionInScreenPercentage, Vector2 sizeInScreenPercentage, Vector2 marginInPanelPercentage) {
        super(new ScreenPercentageTransform(positionInScreenPercentage, sizeInScreenPercentage));
        this.marginInPanelPercentage = marginInPanelPercentage;

        placeholder = new CardPlaceholderUI();

        ScenesManager.getInstance().getActiveScene().instantiate(this);
        ScenesManager.getInstance().getActiveScene().instantiate(placeholder);

        setSprite(ImageLoader.load("/Asset_handbar.png"));

        DragManager.getInstance().setHand(this);
        PanelManager.getInstance().setHand(this);
        TimeManager.getInstance().doLater(() -> {
            ScenesManager.getInstance().addResizable(this);
        });

    }

    /**
     * Adds a card to the hand by instantiating a new placeable card
     **/
    public void addPlaceableCard(CardGameObject card) {
        PlaceableCardUI placeableCardUI = new PlaceableCardUI(card);
        ScenesManager.getInstance().getActiveScene().instantiate(placeableCardUI);
        addPlaceableCard(placeableCardUI);
    }

    /**
     * Adds the placeableCard to the hand at the given index
     **/
    public void addPlaceableCard(int pos, PlaceableCardUI placeableCardUI) {
        heldObjs.add(pos, placeableCardUI);
        placeableCardUI.setUIMode(true);
        updateCardsPositions();
    }

    /**
     * Adds the placeableCard to the hand as last
     **/
    public void addPlaceableCard(PlaceableCardUI placeableCardUI) {
        addPlaceableCard(heldObjs.size(), placeableCardUI);
    }

    /**
     * Removes card from the hand
     **/
    public void removePlaceableCard(PlaceableCardUI placeableCardUI) {
        heldObjs.remove(placeableCardUI);
        updateCardsPositions();
    }

    @Override
    public void onResize() {
        super.onResize();
        updateCardsPositions();
    }

    public void addPlaceholder(Vector2 position) {
        heldObjs.add(placeholder);
        placeholder.setActive(true);
        updateCardsPositions();
        updatePlaceholderPosition(position);
    }

    public int removePlaceholder() {
        int placeholderPosition = heldObjs.indexOf(placeholder);
        heldObjs.remove(placeholder);
        placeholder.setActive(false);
        updateCardsPositions();
        return placeholderPosition;
    }

    public void updatePlaceholderPosition(Vector2 position) {
        float x = position.x;
        int pos = heldObjs.indexOf(placeholder);
        int desiredPos = ((x > xMin) ? 1 : 0) + ((x > xMax) ? 1 : 0);

        if (pos != desiredPos) {
            heldObjs.remove(placeholder);
            heldObjs.add(desiredPos, placeholder);
            updateCardsPositions();
        }

    }


    /**
     * calculates the position and the size of the cards
     * based on the panel dimensions and the margin
     **/
    private void updateCardsPositions() {
        int n = heldObjs.size();

        //do nothing if no card needs to be diplayed
        if (n == 0)
            return;

        //convert dimensions in screen size
        Vector2 handDisplayerSize = getTransform().getScreenSize();
        Vector2 handDisplayerPosition = getTransform().getScreenPosition();
        Vector2 margin = new Vector2(handDisplayerSize.x * marginInPanelPercentage.x, handDisplayerSize.y * marginInPanelPercentage.y);


        //calculate the available region for each card
        float availableRegionSizeX = (handDisplayerSize.x - (n + 1) * margin.x / 2) / n;
        float availableRegionSizeY = (handDisplayerSize.y - margin.y);
        //update the sizes of the draggers based on the calculations
        heldObjs.forEach(dragger ->
                dragger.getTransform().size = new Vector2(availableRegionSizeX, availableRegionSizeY)
        );


        //get the width of each card
        float width = heldObjs.get(0).getTransform().getScreenSize().x * 2;
        //find position of the first card
        float startingPosition = -(n - 1) * (width + margin.x) / 2;
        //find the distance between two consecutive cards
        float displacement = width + margin.x;

        //updates the positions of the draggers based on the calculations
        heldObjs.forEach(dragger ->
                dragger.setPosition(new Vector2(
                        handDisplayerPosition.x + startingPosition + displacement * heldObjs.indexOf(dragger),
                        handDisplayerPosition.y
                ))
        );

        xMin = heldObjs.stream().filter(c -> c != placeholder)
                .map(d -> d.getTransform().getScreenPosition().x).min(Float::compareTo).orElse(0f);
        xMax = heldObjs.stream().filter(c -> c != placeholder)
                .map(d -> d.getTransform().getScreenPosition().x).max(Float::compareTo).orElse(0f);
    }

    @Override
    public void render(GraphicsContext gc) {
        super.render(gc);
    }
}
