package it.polimi.ingsw.lb03.network.server;

import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.utils.Logger;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;

/**
 * SocketClientHandler is a thread that handles communication with a client via a socket.
 * It offers methods to read and write SocketMessages to and from the client.
 */
public abstract class SocketClientHandler extends Thread {
    protected final Socket clientSocket;
    private final ObjectOutputStream output;
    private final ObjectInputStream input;

    public SocketClientHandler(Socket clientSocket) throws IOException {
        this.clientSocket = clientSocket;

        // Streams used to communicate with the client via serialized objects
        this.output = new ObjectOutputStream(clientSocket.getOutputStream());
        this.input = new ObjectInputStream(clientSocket.getInputStream());
    }

    public abstract void run();

    public abstract void close();

    /**
     * @return Returns a unique identifier for the client, such as the IP address or a username
     */
    public abstract String getIdentifier();

    /**
     * Reads a SocketMessage from the client.
     *
     * @return the read SocketMessage, or null if the client has disconnected
     */
    protected SocketMessage read() throws SocketTimeoutException {
        try {
            return (SocketMessage) input.readObject();
        } catch (SocketTimeoutException e) {
            throw e;
        } catch (ClassNotFoundException | IOException e) {
            if (e instanceof ClassNotFoundException) {
                Logger.log.Error("Received unknown object from client: " + clientSocket.getRemoteSocketAddress());
            } else if (e.getMessage() == null) {
                // Received null message, client disconnected
                Logger.log.Warn("Client disconnected: " + clientSocket.getRemoteSocketAddress());
            } else {
                Logger.log.Error("Unable to read message from client: " + clientSocket.getRemoteSocketAddress() + " " + e.getMessage());
            }
            return null;
        }
    }

    /**
     * Sends a SocketMessage to the client.
     *
     * @param message the SocketMessage to send
     */
    public void send(SocketMessage message) {
        try {
            if (!clientSocket.isClosed()) {
                output.writeObject(message);
                output.flush();
                output.reset();
            }
        } catch (IOException e) {
            Logger.log.Error("Unable to send message to client: " + clientSocket.getRemoteSocketAddress() + " " + e.getMessage());
        }
    }
}
