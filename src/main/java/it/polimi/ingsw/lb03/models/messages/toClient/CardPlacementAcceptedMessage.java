package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

import java.util.Arrays;

/**
 * This message is sent by the server to the client to notify that the card placement has been accepted.
 * It contains the available positions where the card can be placed and the updated game items collection.
 */
public final class CardPlacementAcceptedMessage extends SocketMessage {
    private final Vector2[] availablePositions;
    private final GameItemsCollection gameItemsCollection;
    private final int points;

    public CardPlacementAcceptedMessage(Vector2[] availablePositions, GameItemsCollection gameItemsCollection, int points) {
        super(SocketMessageType.CARD_PLACEMENT_ACCEPTED);
        this.gameItemsCollection = gameItemsCollection.copy(); // Copy it to avoid problems with deserialization
        this.availablePositions = availablePositions;
        this.points = points;
    }

    public Vector2[] getAvailablePositions() {
        return availablePositions;
    }

    public GameItemsCollection getGameItemsCollection() {
        return gameItemsCollection;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return "CardPlacementAcceptedMessage{" +
                "availablePositions=" + Arrays.toString(availablePositions) +
                ", gameItemsCollection=" + gameItemsCollection +
                ", points=" + points +
                '}';
    }
}
