package it.polimi.ingsw.lb03.models.messages.toGameServer;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * Message sent by the client to the server to authenticate the connection.
 */
public final class AuthMessage extends SocketMessage {

    private final String playerName;

    public AuthMessage(String playerName) {
        super(SocketMessageType.AUTH);
        this.playerName = playerName;
    }

    public String getPlayerName() {
        return playerName;
    }

    @Override
    public String toString() {
        return "AuthMessage{" +
                "playerName='" + playerName + '\'' +
                '}';
    }
}
