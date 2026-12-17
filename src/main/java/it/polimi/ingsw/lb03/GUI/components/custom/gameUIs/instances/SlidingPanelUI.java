package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.DrawableCardContainer;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ObjectiveCardContainer;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.StatsContainer;
import it.polimi.ingsw.lb03.GUI.gameManagers.InputManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.PanelManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.ScreenPercentageTransform;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import it.polimi.ingsw.lb03.utils.Constants;
import javafx.scene.canvas.GraphicsContext;

public class SlidingPanelUI extends GameUI {
    private final DrawableCardContainer drawableCardContainer;
    private final ObjectiveCardContainer objectiveCardContainer;
    private final StatsContainer statsContainer;
    private final Vector2 hiddenPosition;
    private final Vector2 activePosition;
    private Vector2 desiredPosition;
    private boolean wasHovering = false;

    public SlidingPanelUI(Vector2 hiddenPosition, Vector2 activePosition, Vector2 size) {
        super(new ScreenPercentageTransform(hiddenPosition, size));

        this.hiddenPosition = hiddenPosition;
        this.activePosition = activePosition;
        this.desiredPosition = hiddenPosition;

        setSprite(ImageLoader.load("/Asset_sidebar.png"));


        TimeManager.getInstance().doLater(() -> {
            TimeManager.getInstance().addUpdater(this);
            InputManager.getInstance().addMouseListener(this);
            InputManager.getInstance().addMouseListener(this);
            ScenesManager.getInstance().addResizable(this);
        });

        drawableCardContainer = new DrawableCardContainer(this);
        objectiveCardContainer = new ObjectiveCardContainer(this);
        statsContainer = new StatsContainer(this);
    }

    @Override
    public void update() {
        // detect if mouse is hovering and find desired position of the panel
        detectMouseHovering();

        // move towards desired position (const speed) if not already there
        slidePanel();
    }


    /**
     * Checks if mouse is hovering and computes desired position of the panel
     */
    private void detectMouseHovering() {
        if (isInsideCollider(InputManager.getInstance().getMousePositionThisFrame()) && !wasHovering) {
            desiredPosition = activePosition;
            wasHovering = true;
            prioritizeRendering();
            PanelManager.getInstance().setIsPanelOpened(true);

        } else if (!isInsideCollider(InputManager.getInstance().getMousePositionThisFrame()) && wasHovering) {
            desiredPosition = hiddenPosition;
            wasHovering = false;
            PanelManager.getInstance().setIsPanelOpened(false);
        }
    }


    /**
     * Slides the panel to its desired position
     */
    private void slidePanel() {
        Vector2 currentPosition = getTransform().position;
        if (currentPosition == desiredPosition)
            return;

        Vector2 newPosition = desiredPosition;

        if (Vector2.sub(currentPosition, desiredPosition).magnitude() > 0.05f) {
            Vector2 moveDirection = Vector2.sub(desiredPosition, currentPosition).normalized();
            Vector2 deltaMovement = moveDirection.mul(TimeManager.getInstance().getDeltaTime() * Constants.SLIDING_PANEL_SPEED);
            newPosition = Vector2.add(currentPosition, deltaMovement);
        }
        getTransform().position = newPosition;
        drawableCardContainer.update();
    }

    /**
     * Renders the panel and its children on top of the scene
     */
    private void prioritizeRendering() {
        CustomScene scene = ScenesManager.getInstance().getActiveScene();

        scene.renderAsLast(this);
        drawableCardContainer.prioritizeRendering();
        PanelManager.getInstance().prioritizeRendering();
    }

    @Override
    public void render(GraphicsContext gc) {
        super.render(gc);

        objectiveCardContainer.render(gc);
        statsContainer.render(gc);
    }

    @Override
    public void onResize() {
        drawableCardContainer.update();
    }
}
