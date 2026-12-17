package it.polimi.ingsw.lb03.models.cards;

import java.io.Serializable;

public abstract class Card implements Serializable {
    /**
     * @return the file path of the image to be displayed as front
     */
    public abstract String getFrontImagePath();

    /**
     * @return the file path of the image to be displayed as back
     */
    public abstract String getBackImagePath();
}
