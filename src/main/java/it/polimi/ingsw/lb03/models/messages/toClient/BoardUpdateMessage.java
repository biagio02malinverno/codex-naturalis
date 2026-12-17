package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

import java.util.HashMap;

/**
 * This message is sent by the server to the client when a card is placed on the board
 */
public final class BoardUpdateMessage extends SocketMessage {
    private final String playerUsername;
    private final PlayableCardFace newCard;
    private final Vector2 position;
    private final HashMap<String, Integer> scores;

    public BoardUpdateMessage(String playerUsername, PlayableCardFace newCard, Vector2 position, HashMap<String, Integer> scores) {
        super(SocketMessageType.BOARD_UPDATE);
        this.playerUsername = playerUsername;
        this.newCard = newCard;
        this.position = position;
        this.scores = scores;
    }

    public HashMap<String, Integer> getScores() {
        return scores;
    }

    public Vector2 getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return "BoardUpdateMessage{" +
                "playerUsername='" + playerUsername + '\'' +
                ", newCard=" + newCard +
                ", position=" + position +
                ", scores=" + scores +
                '}';
    }
}
