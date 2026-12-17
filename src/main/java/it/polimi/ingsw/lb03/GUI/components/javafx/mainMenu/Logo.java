package it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu;

import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import javafx.scene.image.ImageView;

public class Logo extends ImageView {


    public Logo() {
        super("Asset_Logo_Codex.png");
    }

    @Override
    public void resize(double v, double v1) {
        float width = ScenesManager.getInstance().getStageWidth() / 4;
        float height = ScenesManager.getInstance().getStageHeight() / 3;
        float desired = Math.min(width, height);
        setFitHeight(desired);
        setFitWidth(desired);
    }
}
