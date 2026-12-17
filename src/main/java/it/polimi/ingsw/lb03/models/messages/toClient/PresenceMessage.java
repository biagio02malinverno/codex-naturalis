package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.Player;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

import java.util.Arrays;

/**
 * Message sent to the client when a new player joins the game
 * Contains current presence state
 */
public final class PresenceMessage extends SocketMessage {
    private final Player[] players;
    private final int maxPlayers;

    public PresenceMessage(Player[] players, int maxPlayers) {
        super(SocketMessageType.PRESENCE);
        this.players = players;
        this.maxPlayers = maxPlayers;
    }

    public Player[] getPlayers() {
        return players;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    @Override
    public String toString() {
        return "PresenceMessage{" +
                "players=" + Arrays.toString(players) +
                '}';
    }
}
