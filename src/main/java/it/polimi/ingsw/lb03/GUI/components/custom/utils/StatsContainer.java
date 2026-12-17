package it.polimi.ingsw.lb03.GUI.components.custom.utils;

import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.ImageViewUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.SlidingPanelUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.TextUI;
import it.polimi.ingsw.lb03.GUI.gameManagers.PanelManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;

public class StatsContainer {
    SlidingPanelUI panel;
    private static final Image[] images = new Image[8];

    GameItemsCollection items = new GameItemsCollection();
    int points = 0;

    private static final Vector2[] IMG_POSITIONS = {
            new Vector2(.24f, .545f),
            new Vector2(.43f, .545f),
            new Vector2(.62f, .545f),
            new Vector2(.81f, .545f),
            new Vector2(.24f, .615f),
            new Vector2(.43f, .615f),
            new Vector2(.62f, .615f),
            new Vector2(.81f, .615f)
    };

    //75

    private static final Vector2 IMG_SIZE = new Vector2(.03f, .025f);

    private static final Vector2[] TEXT_POSITIONS = {
            new Vector2(.315f, .545f),
            new Vector2(.505f, .545f),
            new Vector2(.695f, .545f),
            new Vector2(.885f, .545f),
            new Vector2(.315f, .615f),
            new Vector2(.505f, .615f),
            new Vector2(.695f, .615f),
            new Vector2(.885f, .615f)

    };

    private static final Vector2 TEXT_SIZE = new Vector2(.028f, .025f);

    private List<TextUI> texts = new ArrayList<>();
    private List<ImageViewUI> imageViews = new ArrayList<>();


    public StatsContainer(SlidingPanelUI panel) {
        this.panel = panel;
        PanelManager.getInstance().setStatsContainer(this);
        initImages();
        build();
    }

    private void initImages() {
        images[0] = new Image("/resource_animal.png");
        images[1] = new Image("/resource_fungi.png");
        images[2] = new Image("/resource_insect.png");
        images[3] = new Image("/resource_plant.png");
        images[4] = new Image("/object_inkwell.png");
        images[5] = new Image("/object_manuscript.png");
        images[6] = new Image("/object_quill.png");
        images[7] = new Image("/coin.png");
    }

    public void render(GraphicsContext gc) {
        imageViews.forEach(i -> i.render(gc));
        texts.forEach(t -> t.render(gc));
    }

    private void build() {
        Transform panelTransform = panel.getTransform();

        for (int i = 0; i < images.length; i++) {
            imageViews.add(new ImageViewUI(
                    images[i],
                    IMG_POSITIONS[i],
                    IMG_SIZE,
                    panelTransform
            ));

            TextUI t = new TextUI(
                    "00",
                    TEXT_POSITIONS[i],
                    TEXT_SIZE,
                    panelTransform
            );
            t.setFontWeight(FontWeight.BOLD);
            texts.add(t);
        }

        updateText();
    }

    public void updateStats(GameItemsCollection items, int points) {
        this.items = items;
        this.points = points;
        updateText();
    }

    private void updateText() {
        List<Integer> values = items.asList();

        for (int i = 0; i < values.size(); i++) {
            texts.get(i).setInt(values.get(i));
        }
        texts.get(7).setInt(points);
    }
}
