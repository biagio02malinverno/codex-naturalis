package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

import java.util.HashMap;

/**
 * This message is sent by the server to the client when the game ends
 */
public final class GameEndedMessage extends SocketMessage {
    HashMap<String, Integer> scores;

    public GameEndedMessage(HashMap<String, Integer> scores) {
        super(SocketMessageType.GAME_ENDED);
        this.scores = scores;
    }

    public HashMap<String, Integer> getScores() {
        return scores;
    }

    @Override
    public String toString() {
        return "GameEndedMessage{" +
                "scores=" + scores +
                '}';
    }
}
