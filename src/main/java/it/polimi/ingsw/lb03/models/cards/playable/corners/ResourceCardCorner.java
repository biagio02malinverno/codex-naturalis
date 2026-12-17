package it.polimi.ingsw.lb03.models.cards.playable.corners;

import it.polimi.ingsw.lb03.models.cards.CardItem;

public class ResourceCardCorner extends CardCorner {
    private final CardItem resource;

    public ResourceCardCorner(CardItem resource) {
        this.resource = resource;
    }

    @Override
    public CardItem getItem() {
        return resource;
    }
}
