package it.polimi.ingsw.lb03.models.cards.playable.corners;

import it.polimi.ingsw.lb03.models.cards.CardItem;

public class ObjectCardCorner extends CardCorner {
    private final CardItem object;

    public ObjectCardCorner(CardItem object) {
        this.object = object;
    }

    @Override
    public CardItem getItem() {
        return object;
    }
}
