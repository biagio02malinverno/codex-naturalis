package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * This class is the message that the server sends to the client when a ping is requested
 * Used to check if the connection is still alive
 */
public final class PingMessage extends SocketMessage {
    public PingMessage() {
        super(SocketMessageType.PING);
    }

    @Override
    public String toString() {
        return "PingMessage{}";
    }
}