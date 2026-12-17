package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * This message is sent by the server to the client when the last round starts
 * Indicates the player who started the last round by reaching the score threshold
 */
public final class LastRoundMessage extends SocketMessage {
    private final String startedBy;

    public LastRoundMessage(String startedBy) {
        super(SocketMessageType.LAST_ROUND);
        this.startedBy = startedBy;
    }

    /**
     * @return the username of the player who started the last round
     */
    public String getStartedBy() {
        return startedBy;
    }

    @Override
    public String toString() {
        return "LastRoundMessage{" +
                "startedBy='" + startedBy + '\'' +
                '}';
    }
}
