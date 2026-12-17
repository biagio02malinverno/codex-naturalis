package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.messages.ErrorSocketMessageType;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * This class is the message that the server sends to the client when an error occurs
 */
public final class ErrorMessage extends SocketMessage {
    private final ErrorSocketMessageType errorType;
    private final String message;

    public ErrorMessage(ErrorSocketMessageType type, String message) {
        super(SocketMessageType.ERROR);
        this.message = message;
        this.errorType = type;
    }

    public ErrorSocketMessageType getErrorType() {
        return errorType;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "ErrorMessage{" +
                "errorType='" + errorType + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
