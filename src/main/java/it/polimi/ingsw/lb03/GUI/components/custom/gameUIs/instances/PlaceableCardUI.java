package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.controllers.GameState;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CardGameObject;
import it.polimi.ingsw.lb03.GUI.gameManagers.*;
import it.polimi.ingsw.lb03.GUI.maths.SecondOrderDifferentialSolver;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import it.polimi.ingsw.lb03.controllers.Store;
import javafx.scene.input.MouseEvent;


/**
 * UI component used to drag cards in the game region
 **/
public class PlaceableCardUI extends HoldableUI {
    private final CardGameObject card;
    private boolean isDragging = false;
    private boolean hasReleased = false;
    private boolean wasHoveringHand = true;
    SecondOrderDifferentialSolver dynamics;

    private boolean flippin = false;
    private boolean flipped = false;

    /**
     * Creates a UI dragger for the given card
     **/
    public PlaceableCardUI(CardGameObject card) {
        super();

        setSprite(card.getSprite());
        this.card = card;

        ScenesManager.getInstance().getActiveScene().instantiate(card);
        card.setActive(false);

        TimeManager.getInstance().doLater(() -> {
            TimeManager.getInstance().addUpdater(this);
            InputManager.getInstance().addMouseListener(this);
        });
    }

    public void flip() {
        card.flip();
        setSprite(card.getSprite());
    }

    public CardGameObject getCardGameObject() {
        return card;
    }

    @Override
    public void onMousePressed(MouseEvent mouseEvent) {
        switch (mouseEvent.getButton()) {
            //on mouse left click
            case PRIMARY -> handleLeftMouseClick();
            //on mouse right click
            case SECONDARY -> handleRightMouseClick();

        }
    }

    private void handleLeftMouseClick() {
        if (isDragging)
            hasReleased = true;
        else
            handleDragStart();
    }

    private void handleDragStart() {
        //do nothing if another dragger is already moving, panel is opened, or it's not time to place
        if (cantDrag())
            return;

        //render this card as last (on top of all the other cards)
        prioritizeRendering();

        isDragging = true;
        DragManager.getInstance().handleDraggerPressed(this);

        refreshDynamics();
    }

    private void handleDragEnd() {
        isDragging = false;
        hasReleased = false;
        DragManager.getInstance().handleDraggerReleased();
    }

    private void prioritizeRendering() {
        CustomScene activeScene = ScenesManager.getInstance().getActiveScene();
        activeScene.renderAsLast(this);
        activeScene.renderAsLast(card);
    }

    private boolean cantDrag() {
        return DragManager.getInstance().isDragging() || PanelManager.getInstance().isPanelOpened() ||
                Store.getInstance().getGameState() != GameState.PLACING;
    }

    public void refreshDynamics() {
        dynamics = new SecondOrderDifferentialSolver(1f, .6f, 1f, getTransform().getScreenPosition());
    }


    private void handleRightMouseClick() {
        flippin = true;
    }

    private void handleFlip() {
        float speed = 10 * ((flipped) ? -1 : 1);

        float scale = getTransform().scale.y;
        scale -= speed * TimeManager.getInstance().getDeltaTime();
        Vector2 newScale = new Vector2(1, scale);

        getTransform().scale = newScale;
        card.getTransform().scale = newScale;

        if (scale < 0 && !flipped) {
            card.flip();
            setSprite(card.getSprite());
            flipped = true;
        }
        if (scale >= 1 && flipped) {
            getTransform().scale = new Vector2(1, 1);
            card.getTransform().scale = new Vector2(1, 1);
            flipped = false;
            flippin = false;
        }

    }


    @Override
    public void update() {
        if (hasReleased) {
            handleDragEnd();
        }
        if (isDragging) {
            handleDrag();
        }
        if (flippin) {
            handleFlip();
        }
    }

    /**
     * handles mouse drag changing position and display mode
     **/
    private void handleDrag() {
        boolean isHoveringHand = DragManager.getInstance().getHand().isInsideCollider(getTransform().position);

        //if inside game zone turn into game object display mode
        if (wasHoveringHand && !isHoveringHand || !wasHoveringHand && isHoveringHand) {
            setUIMode(isHoveringHand);
            wasHoveringHand = isHoveringHand;
        }

        //if not snapped on a placer follow mouse
        if (!DragManager.getInstance().isHoveringAPlacer(this))
            followMouse();
    }


    /**
     * smooth mouse follow
     **/
    private void followMouse() {
        Vector2 target = InputManager.getInstance().getMousePositionThisFrame();
        Vector2 desiredPosition = dynamics.solve(TimeManager.getInstance().getDeltaTime(), target);
        setPosition(desiredPosition);
    }

    /**
     * @param isUIMode if true the card will be shown in screen coordinates,
     *                 if false the card will be shown in world coordinates
     **/
    @Override
    public void setUIMode(boolean isUIMode) {
        if (this.isActive() == isUIMode)
            return;

        this.setActive(isUIMode);
        card.setActive(!isUIMode);
    }


    /**
     * sets position of both the card and the dragger
     **/
    @Override
    public void setPosition(Vector2 position) {
        getTransform().position = position;
        card.getTransform().position = ScenesManager.getInstance().getActiveCamera().screenToWorldCoords(position);
    }

}
