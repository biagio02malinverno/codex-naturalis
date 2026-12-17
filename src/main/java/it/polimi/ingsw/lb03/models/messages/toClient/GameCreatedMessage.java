package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * Message sent to the client when a new game is created
 * Contains the MatchInfo of the new game, used for the game creator to join his own game
 */
public final class GameCreatedMessage extends SocketMessage {
    private final MatchInfo matchInfo;

    public GameCreatedMessage(MatchInfo matchInfo) {
        super(SocketMessageType.GAME_CREATED);
        this.matchInfo = matchInfo;
    }

    public MatchInfo getMatchInfo() {
        return matchInfo;
    }
}
