package it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu;

import it.polimi.ingsw.lb03.controllers.Store;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SoundButton extends ImageView {
    private boolean isOn = true;

    public SoundButton() {
        super("soundOn.png");
        setFitWidth(60);
        setFitHeight(60);
        translateXProperty().set(10);
        translateYProperty().set(10);

        onMouseClickedProperty().set(e -> {
            isOn = !isOn;
            Store.getInstance().getAudio().setEnabled(isOn);
            if (isOn)
                setImage(new Image("soundOn.png"));
            else
                setImage(new Image("soundOff.png"));
        });
    }
}
