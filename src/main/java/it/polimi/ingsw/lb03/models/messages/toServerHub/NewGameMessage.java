package it.polimi.ingsw.lb03.models.messages.toServerHub;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * Message sent by the client to request the creation of a new game
 */
public final class NewGameMessage extends SocketMessage {
    private final int maxPlayers;
    private final String ownerUsername;

    public NewGameMessage(int maxPlayers, String ownerUsername) {
        super(SocketMessageType.NEW_GAME);
        this.maxPlayers = maxPlayers;
        this.ownerUsername = ownerUsername;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public String getOwnerUsername() {
        return ownerUsername;
    }

    @Override
    public String toString() {
        return "NewGameMessage{" +
                "maxPlayers=" + maxPlayers +
                ", ownerUsername='" + ownerUsername + '\'' +
                '}';
    }
}
