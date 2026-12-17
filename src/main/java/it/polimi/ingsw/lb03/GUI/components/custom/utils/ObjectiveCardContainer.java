package it.polimi.ingsw.lb03.GUI.components.custom.utils;

import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.ImageViewUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.SlidingPanelUI;
import it.polimi.ingsw.lb03.GUI.gameManagers.PanelManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.Arrays;
import java.util.Objects;

public class ObjectiveCardContainer {
    SlidingPanelUI panel;
    private ImageViewUI[] objectiveCards = new ImageViewUI[3];

    private static final Vector2[] OBJECTIVE_CARDS_POSITIONS = {
            new Vector2(.38f, .77f),
            new Vector2(.77f, .77f),
            new Vector2(.575f, .91f)
    };
    private static final Vector2 PANEL_CARD_SIZE = new Vector2(.2f, .06f);

    public ObjectiveCardContainer(SlidingPanelUI panel) {
        this.panel = panel;
        PanelManager.getInstance().setObjectiveCardContainer(this);
    }

    public void render(GraphicsContext gc) {
        Arrays.stream(objectiveCards).filter(Objects::nonNull).forEach(c -> c.render(gc));
    }

    public void addObjectiveCard(Image sprite, int position) {
        objectiveCards[position] = new ImageViewUI(
                sprite,
                OBJECTIVE_CARDS_POSITIONS[position],
                PANEL_CARD_SIZE,
                panel.getTransform()
        );
    }
}
