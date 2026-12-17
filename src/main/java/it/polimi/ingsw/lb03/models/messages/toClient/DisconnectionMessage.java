package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * This message is sent by the server to the client when a player disconnects
 */
public final class DisconnectionMessage extends SocketMessage {
    private final String playerName;

    public DisconnectionMessage(String playerName) {
        super(SocketMessageType.DISCONNECTION);
        this.playerName = playerName;
    }

    public String getPlayerName() {
        return playerName;
    }

    @Override
    public String toString() {
        return "DisconnectionMessage{" +
                "playerName='" + playerName + '\'' +
                '}';
    }
}
