package it.polimi.ingsw.lb03.models.messages.toGameServer;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * This message is sent by the client to the server when the player wants to place a card on the board
 */
public final class PlaceCardMessage extends SocketMessage {
    private final Vector2 position;
    private final PlayableCardFace card;

    public PlaceCardMessage(Vector2 position, PlayableCardFace card) {
        super(SocketMessageType.PLACE_CARD);
        this.position = position;
        this.card = card;
    }

    public Vector2 getPosition() {
        return position;
    }

    public PlayableCardFace getCard() {
        return card;
    }

    @Override
    public String toString() {
        return "PlaceCardMessage{" +
                "position=" + position +
                ", card=" + card +
                '}';
    }
}
