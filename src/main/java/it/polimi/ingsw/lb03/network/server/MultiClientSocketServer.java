package it.polimi.ingsw.lb03.network.server;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.utils.Logger;

import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * MultiClientSocketServer is an abstract class that represents a server that can handle multiple clients.
 *
 * @param <T> the type of the client handler
 */
public abstract class MultiClientSocketServer<T extends SocketClientHandler> extends Thread {
    protected ServerSocket serverSocket;
    protected final List<T> clients = Collections.synchronizedList(new ArrayList<>());

    /**
     * Broadcasts a message to all connected clients.
     * If there are no clients or the server socket is closed, the message is not broadcast.
     *
     * @param message the message to broadcast
     */
    public void broadcast(SocketMessage message) {
        if (clients.isEmpty()) {
            Logger.log.Warn("Trying to broadcast " + message.getType() + " to no clients");
            return;
        }
        for (T handler : clients) {
            handler.send(message);
        }
    }

    /**
     * Broadcasts a message to all connected clients except one.
     * Normally used to broadcast a message to all clients except the one that sent the message.
     *
     * @param message the message to broadcast
     * @param except  the client to exclude from the broadcast
     */
    public void sendToMany(SocketMessage message, T except) {
        if (clients.isEmpty()) {
            Logger.log.Warn("Trying to broadcast " + message.getType() + " to no clients");
            return;
        }
        for (T handler : clients) {
            if (handler != except)
                handler.send(message);
        }
    }

    /**
     * Stops the server and closes all client connections.
     */
    public abstract void close();

    /**
     * Removes a client from the list of connected clients.
     *
     * @param client the client to remove
     */
    public abstract void removeClient(T client);
}
