package it.polimi.ingsw.lb03.network.client;

import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.toClient.GameCreatedMessage;
import it.polimi.ingsw.lb03.models.messages.toClient.MatchesListMessage;

import java.io.IOException;

/**
 * This class represents a client that connects to the server hub
 */
public final class ServerHubClient extends SocketClient {

    public ServerHubClient() throws IOException {
        super(Store.getInstance().getServerUrl(), 8080);
    }

    @Override
    protected void handleMessage(SocketMessage message) {
        switch (message.getType()) {
            case MATCHES_LIST -> {
                MatchesListMessage mlm = (MatchesListMessage) message;
                Store.getInstance().getController().updateGameList(mlm.getMatches());
            }
            case GAME_CREATED -> {
                GameCreatedMessage gcm = (GameCreatedMessage) message;
                Store.getInstance().getController().joinGame(gcm.getMatchInfo());
            }
        }
    }
}
