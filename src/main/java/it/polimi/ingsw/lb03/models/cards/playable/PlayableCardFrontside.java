package it.polimi.ingsw.lb03.models.cards.playable;

import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.corners.CardCorners;

public class PlayableCardFrontside extends PlayableCardFace {

    public PlayableCardFrontside(CardItem resourceType, CardCorners corners, String imagePath) {
        super(resourceType, corners, imagePath);
    }

    @Override
    public GameItemsCollection getItems() {
        GameItemsCollection stats = new GameItemsCollection();
        stats.add(getItemsFromCorners());

        return stats;
    }

    public boolean isGold() {
        return false;
    }
}
