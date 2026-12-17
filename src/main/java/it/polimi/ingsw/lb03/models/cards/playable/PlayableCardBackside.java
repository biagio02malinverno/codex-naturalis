package it.polimi.ingsw.lb03.models.cards.playable;

import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.corners.CardCorners;

import java.util.Arrays;

// TODO: Replace items from CardItem[] to GameItemsCollection
public final class PlayableCardBackside extends PlayableCardFace {
    // "Backside" is the face with permanent resources
    // For Resource and Gold Cards, it is the back face, with all 4 Empty Corners and 1 permanent Resource
    // For Starter Cards, it is actually the front face, with Empty or Hidden Corners and 1 or more permanent Resources
    private final CardItem[] items;

    public PlayableCardBackside(CardItem resourceType, CardCorners corners, String imagePath, CardItem[] items) {
        super(resourceType, corners, imagePath);
        this.items = items;
    }

    @Override
    public GameItemsCollection getItems() {
        GameItemsCollection items = getPermanentItems();
        items.add(getItemsFromCorners());
        return items;
    }

    public GameItemsCollection getPermanentItems() {
        GameItemsCollection items = new GameItemsCollection();
        Arrays.stream(this.items).forEach(items::add);
        return items;
    }

}
