package it.polimi.ingsw.lb03.models.cards.playable;

import it.polimi.ingsw.lb03.models.cards.Card;

import java.io.Serializable;

public class PlayableCard extends Card implements Serializable {
    private PlayableCardFace activeFace;
    private final PlayableCardFrontside frontside;
    private final PlayableCardBackside backside;

    public PlayableCardFace getActiveFace() {
        return activeFace;
    }

    public void flip() {
        activeFace = (activeFace == frontside) ? backside : frontside;
    }

    public void setActiveFace(PlayableCardFace activeFace) {
        if (activeFace != frontside && activeFace != backside)
            throw new RuntimeException("This face doesn't belong to this card");

        this.activeFace = activeFace;
    }

    public PlayableCard(PlayableCardFrontside frontside, PlayableCardBackside backside) {
        this.frontside = frontside;
        this.backside = backside;
        this.activeFace = frontside;
    }

    public PlayableCardFrontside getFrontside() {
        return frontside;
    }

    public PlayableCardBackside getBackside() {
        return backside;
    }

    @Override
    public String getFrontImagePath() {
        return frontside.getImagePath();
    }

    @Override
    public String getBackImagePath() {
        return backside.getImagePath();
    }
}
