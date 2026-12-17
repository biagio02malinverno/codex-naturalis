package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

import java.util.ArrayList;

/**
 * This message is sent by the server to the client to update the drawable cards
 */
public final class DrawableCardsUpdateMessage extends SocketMessage {
    private final ArrayList<PlayableCard> drawableCards;

    public DrawableCardsUpdateMessage(ArrayList<PlayableCard> drawableCards) {
        super(SocketMessageType.DRAWABLE_CARDS_UPDATE);
        this.drawableCards = drawableCards;
    }

    public ArrayList<PlayableCard> getDrawableCards() {
        return drawableCards;
    }

    @Override
    public String toString() {
        return "DrawableCardsUpdateMessage{" +
                "drawableCards=" + drawableCards +
                '}';
    }
}
