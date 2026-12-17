package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.List;

public class CardPlaceholderUI extends HoldableUI {
    private final List<Image> frames = new ArrayList<>();
    private final float fps = 3;
    private int currentFrame = 0;
    private float timeSinceLastFrame = 0;

    public CardPlaceholderUI() {
        super();

        frames.add(ImageLoader.load("/Asset_Card_Frame1.png"));
        frames.add(ImageLoader.load("/Asset_Card_Frame2.png"));
        frames.add(ImageLoader.load("/Asset_Card_Frame3.png"));


        TimeManager.getInstance().doLater(() -> TimeManager.getInstance().addUpdater(this));
    }

    @Override
    public void update() {
        timeSinceLastFrame += TimeManager.getInstance().getDeltaTime();
        if (timeSinceLastFrame > 1 / fps) {
            timeSinceLastFrame = 0;
            setSprite(frames.get(currentFrame % frames.size()));
            currentFrame++;
        }
    }

}
