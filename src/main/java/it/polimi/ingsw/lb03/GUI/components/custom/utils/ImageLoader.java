package it.polimi.ingsw.lb03.GUI.components.custom.utils;

import javafx.scene.image.Image;

public class ImageLoader {

    public static Image load(String path) {
        Image sprite;
        sprite = new Image(path);
        return sprite;
    }

}
