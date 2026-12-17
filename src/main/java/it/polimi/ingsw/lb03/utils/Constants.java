package it.polimi.ingsw.lb03.utils;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;

public final class Constants {
    /**
     * Distance between two connected cards on the x-axis
     */
    public static final float CARDS_CENTER_GAP_X = 4.68f;

    /**
     * Distance between two connected cards on the y-axis
     */
    public static final float CARDS_CENTER_GAP_Y = 2.39f;

    public static final Vector2 CARDS_CENTER_GAP = new Vector2(CARDS_CENTER_GAP_X, CARDS_CENTER_GAP_Y);

    /**
     * Panel's speed while changing state from active to hidden
     */
    public static final float SLIDING_PANEL_SPEED = 1f;

    public static final float CARD_ASPECT_RATIO = 1.5f;
}
