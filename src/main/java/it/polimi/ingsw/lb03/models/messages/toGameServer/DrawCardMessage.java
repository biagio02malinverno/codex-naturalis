package it.polimi.ingsw.lb03.models.messages.toGameServer;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * This message is sent by the client to the server to draw a card from the deck
 */
public final class DrawCardMessage extends SocketMessage {
    // The index of the card to draw (0 to 6)
    private final int cardIndex;

    public DrawCardMessage(int cardIndex) {
        super(SocketMessageType.DRAW_CARD);
        this.cardIndex = cardIndex;
    }

    public int getCardIndex() {
        return cardIndex;
    }

    @Override
    public String toString() {
        return "DrawCardMessage{" +
                "cardIndex=" + cardIndex +
                '}';
    }
}
