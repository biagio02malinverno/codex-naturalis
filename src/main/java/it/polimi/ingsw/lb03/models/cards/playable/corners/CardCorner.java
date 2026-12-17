package it.polimi.ingsw.lb03.models.cards.playable.corners;

import it.polimi.ingsw.lb03.models.cards.CardItem;

import java.io.Serializable;

public abstract class CardCorner implements Serializable {

    /**
     * Get the resource of the card corner
     *
     * @return the resource of the card corner or null
     */
    public CardItem getItem() {
        return null;
    }

    /**
     * Check if the card corner is hidden. if so we can't place a card on it
     *
     * @return true if the card corner is hidden, false otherwise
     */
    public boolean isHidden() {
        return false;
    }
}
