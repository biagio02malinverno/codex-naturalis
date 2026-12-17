package it.polimi.ingsw.lb03.network.server;

import it.polimi.ingsw.lb03.models.MatchInfo;
import it.polimi.ingsw.lb03.models.messages.toClient.MatchesListMessage;
import it.polimi.ingsw.lb03.utils.Logger;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static it.polimi.ingsw.lb03.utils.NetworkInterfaceHelper.getLocalIpAddresses;

/**
 * ServersHub handles the creation of GameServers and the management of their lifecycle.
 */
public final class ServersHub extends MultiClientSocketServer<ServersHubClientHandler> {
    private final int port;
    private ServerSocket serverSocket;
    private final List<GameServer> gameServers = Collections.synchronizedList(new ArrayList<>());

    public ServersHub(int port) {
        this.port = port;
    }

    public static void main(String[] args) {
        ServersHub server = new ServersHub(8080);
        server.start();
    }

    public void run() {
        try {
            serverSocket = new ServerSocket(port);
        } catch (IOException e) {
            // Probably port already in use
            Logger.log.Error(e.getMessage());
            return;
        }
        Logger.log.Info("ServersHub started on port " + port);
        try {
            Logger.log.Info("Local IP addresses: " + getLocalIpAddresses());
        } catch (SocketException e) {
            Logger.log.Error("Couldn't get local IP addresses: " + e.getMessage());
        }

        while (!serverSocket.isClosed() && !Thread.currentThread().isInterrupted()) {
            try {
                Socket socket = serverSocket.accept();
                // `.getRemoteSocketAddress()` returns the address in the format `/address:port` so we remove the `/` at the start
                String name = socket.getRemoteSocketAddress().toString().substring(1);
                Logger.log.Info("Client connected: " + name);

                ServersHubClientHandler handler = new ServersHubClientHandler(socket, this);
                handler.setName("server_hub_client_" + name);
                handler.start();

                // Add the client to the list of connected clients
                clients.add(handler);
            } catch (IOException e) {
                // Server socket closed
                Logger.log.Error(e.getMessage());
                break;
            }
        }

        Logger.log.Warn("Shutting down.");
        close();
    }

    public MatchInfo newGame(int maxPlayers, String ownerUsername) {
        GameServer gameServer = new GameServer(this, maxPlayers, ownerUsername);
        gameServers.add(gameServer);
        gameServer.start();

        Logger.log.Info("New game server started at " + gameServer.getServerSocket().getLocalSocketAddress());

        return gameServer.getMatchInfo();
    }

    /**
     * Broadcasts a MatchListMessage with the current games
     */
    public void sendMatchesListBroadcast() {
        broadcast(new MatchesListMessage(getMatches()));
    }

    /**
     * @return an array of matches available
     */
    public MatchInfo[] getMatches() {
        ArrayList<MatchInfo> matches = new ArrayList<>();

        // Add all the matches that are not full
        gameServers.stream()
                .filter(gameServer -> !gameServer.isGameFull())
                .forEach(gameServer -> matches.add(gameServer.getMatchInfo()));

        return matches.toArray(MatchInfo[]::new);
    }

    @Override
    public void close() {
        try {
            serverSocket.close();
            clients.forEach(ServersHubClientHandler::close);
            gameServers.forEach(GameServer::close);
        } catch (IOException e) {
            Logger.log.Error(e.getMessage());
        }
    }

    @Override
    public void removeClient(ServersHubClientHandler client) {
        clients.remove(client);
    }

    /**
     * Removes a game server from the list of game servers
     * Used when there are no clients left in the game server
     *
     * @param gameServer the game server to remove
     */
    public void removeGameServer(GameServer gameServer) {
        gameServers.remove(gameServer);
        // Notify all the clients that a game hs been removed
        sendMatchesListBroadcast();
    }
}
