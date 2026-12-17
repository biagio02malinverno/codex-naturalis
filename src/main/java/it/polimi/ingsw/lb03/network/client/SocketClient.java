package it.polimi.ingsw.lb03.network.client;

import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.utils.Logger;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 * This class represents a client that connects to the server
 */
public abstract class SocketClient extends Thread {
    private final Socket socket;
    private final ObjectOutputStream out;
    private final ObjectInputStream in;

    public SocketClient(String serverUrl, int port) throws IOException {
        socket = new Socket(serverUrl, port);
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
    }

    @Override
    public void run() {
        while (!socket.isClosed() && !Thread.currentThread().isInterrupted()) {
            try {
                if (in.readObject() instanceof SocketMessage message) {
                    handleMessage(message);
                }
            } catch (Exception e) {
                if (socket.isClosed()) {
                    Logger.log.Warn("Socket has been closed. Stopping client thread.");
                    return;
                } else {
                    Logger.log.Error("Error reading message from server: " + e.getMessage());
                    Store.getInstance().getController().handleException("Could not communicate with server");
                }
            }

        }
    }

    /**
     * Closes the socket and streams
     */
    public void close() {
        try {
            out.close();
            in.close();
            socket.close();
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            Logger.log.Error("Error happened closing the connection: " + e.getMessage());
            Store.getInstance().getController().handleException("Could not close connection with the server");
        }
    }

    /**
     * Sends a message to the server
     *
     * @param message the message to send
     */
    public void send(SocketMessage message) {
        try {
            out.writeObject(message);
            out.flush();
            out.reset();
        } catch (IOException e) {
            Logger.log.Error("Error communicating with server: " + e.getMessage());
            Store.getInstance().getController().handleException("Could not communicate with server");
        }
    }

    /**
     * Handles a message received from the server
     *
     * @param message the message to handle
     */
    protected abstract void handleMessage(SocketMessage message);
}