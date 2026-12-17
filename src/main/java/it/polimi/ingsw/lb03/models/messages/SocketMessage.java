package it.polimi.ingsw.lb03.models.messages;

import java.io.Serializable;

/**
 * This class is the abstract class for all the messages that the server and the client exchange
 */
public abstract class SocketMessage implements Serializable {
    protected SocketMessageType type;

    public SocketMessage(SocketMessageType type) {
        this.type = type;
    }

    public SocketMessageType getType() {
        return this.type;
    }
}
