package it.polimi.ingsw.lb03.network.server;

import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;
import it.polimi.ingsw.lb03.models.messages.toClient.GameCreatedMessage;
import it.polimi.ingsw.lb03.models.messages.toClient.MatchesListMessage;
import it.polimi.ingsw.lb03.models.messages.toServerHub.NewGameMessage;
import it.polimi.ingsw.lb03.utils.Logger;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Objects;

public final class ServersHubClientHandler extends SocketClientHandler {
    private final ServersHub serversHub;

    public ServersHubClientHandler(Socket clientSocket, ServersHub serversHub) throws IOException {
        super(clientSocket);

        this.serversHub = serversHub;
    }

    @Override
    public void run() {
        sendMatchesList();

        while (!Thread.currentThread().isInterrupted()) {
            SocketMessage message = null;
            try {
                message = read();
            } catch (SocketTimeoutException ignored) {
                // We don't care about timeouts
            }

            if (message == null) {
                break;
            }

            handleMessage(message);
        }

        this.close();
    }

    private void handleMessage(SocketMessage message) {
        if (Objects.requireNonNull(message.getType()) == SocketMessageType.NEW_GAME) {
            NewGameMessage ngm = (NewGameMessage) message;
            MatchInfo matchInfo = serversHub.newGame(ngm.getMaxPlayers(), ngm.getOwnerUsername());
            // Notify the owner of the match that the game has been created
            send(new GameCreatedMessage(matchInfo));
            // Notify all clients of the new match created (except the owner)
            serversHub.sendToMany(new MatchesListMessage(serversHub.getMatches()), this);
        } else {
            Logger.log.Error("Unknown message type: " + message.getType());
        }
    }

    /**
     * Sends the list of matches to the client
     */
    private void sendMatchesList() {
        send(new MatchesListMessage(serversHub.getMatches()));
    }

    @Override
    public void close() {
        try {
            clientSocket.close();
            Logger.log.Info("Client connection closed " + getIdentifier());
            serversHub.removeClient(this);
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            Logger.log.Error("Unable to close client socket: " + getIdentifier() + " " + e.getMessage());
        }
    }

    @Override
    public String getIdentifier() {
        return clientSocket.getRemoteSocketAddress().toString();
    }
}
