package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * This class is the message that the server sends to the clients when it's the next player's turn
 */
public final class NextTurnMessage extends SocketMessage {
    private final String playerName;

    public NextTurnMessage(String playerName) {
        super(SocketMessageType.NEXT_TURN);
        this.playerName = playerName;
    }

    public String getPlayerName() {
        return playerName;
    }

    @Override
    public String toString() {
        return "NextTurnMessage{" +
                "playerName='" + playerName + '\'' +
                '}';
    }
}
