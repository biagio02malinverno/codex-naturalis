package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.controllers.GUIController;
import it.polimi.ingsw.lb03.controllers.GameState;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CardGameObject;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.gameManagers.*;
import it.polimi.ingsw.lb03.GUI.maths.SecondOrderDifferentialSolver;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.FixedRatioTransform;
import it.polimi.ingsw.lb03.controllers.Store;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class DrawableCardUI extends GameUI {
    private boolean isDragging = false;
    private boolean hasReleased = false;
    private CardGameObject card;
    private SecondOrderDifferentialSolver dynamics;

    public DrawableCardUI(CardGameObject card, Vector2 position, Vector2 size) {
        super(new FixedRatioTransform(
                position,
                size,
                card.getTransform().getAspectRatio()
        ));

        this.card = card;
        setSprite(card.getSprite());

        TimeManager.getInstance().doLater(() -> {
            InputManager.getInstance().addMouseListener(this);
            TimeManager.getInstance().addUpdater(this);
        });

    }

    public CardGameObject getCard() {
        return card;
    }

    @Override
    public void onMousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == MouseButton.PRIMARY)
            handleLeftMouseClick();
    }


    private void handleLeftMouseClick() {
        if (!isDragging)
            handleDragStart();
        else
            hasReleased = true;
    }

    private void handleDragStart() {
        if (Store.getInstance().getGameState() != GameState.DRAWING || PanelManager.getInstance().isDragging())
            return;

        isDragging = true;
        ScenesManager.getInstance().getActiveScene().renderAsLast(this);
        PanelManager.getInstance().handleDragStart(this);

        dynamics = new SecondOrderDifferentialSolver(1f, .6f, 1f, getTransform().getScreenPosition());
    }


    @Override
    public void update() {
        if (hasReleased) {
            handleDragRelease();
        }
        if (isDragging) {
            PanelManager.getInstance().checkHovering();
            followMouse();
        }
    }

    private void handleDragRelease() {
        isDragging = false;
        hasReleased = false;
        PanelManager.getInstance().handleDragEnd();
    }


    private void followMouse() {
        Vector2 target = InputManager.getInstance().getMousePositionThisFrame();
        getTransform().position = dynamics.solve(TimeManager.getInstance().getDeltaTime(), target);
    }
}
