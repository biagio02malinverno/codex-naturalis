package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

import java.util.Arrays;

/**
 * This message is sent to the client to inform it about the list of matches available
 * along with their information
 */
public final class MatchesListMessage extends SocketMessage {
    private final MatchInfo[] matches;

    public MatchesListMessage(MatchInfo[] matches) {
        super(SocketMessageType.MATCHES_LIST);
        this.matches = matches;
    }

    public MatchInfo[] getMatches() {
        return matches;
    }

    @Override
    public String toString() {
        return "MatchesListMessage{" +
                "matches=" + Arrays.toString(matches) +
                '}';
    }
}
