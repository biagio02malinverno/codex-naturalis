package it.polimi.ingsw.lb03.models.cards.playable;

import it.polimi.ingsw.lb03.models.cards.CardItem;

public final class ResourceCard extends PlayableCard {
    private final CardItem resourceType;

    public ResourceCard(CardItem resourceType, PlayableCardFrontside frontside, PlayableCardBackside backside) {
        super(frontside, backside);

        this.resourceType = resourceType;
    }
}
