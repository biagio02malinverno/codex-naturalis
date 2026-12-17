package it.polimi.ingsw.lb03.models.messages.toGameServer;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * This class is the message that the client sends to the server to respond to a ping message
 */
public final class PongMessage extends SocketMessage {
    public PongMessage() {
        super(SocketMessageType.PONG);
    }

    @Override
    public String toString() {
        return "PongMessage{}";
    }
}
