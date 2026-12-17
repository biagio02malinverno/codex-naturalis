package it.polimi.ingsw.lb03.models.messages;

public enum ErrorSocketMessageType {
    INVALID_PLACEMENT,
    NAME_ALREADY_TAKEN;

    public String getMessage() {
        return switch (this) {
            case INVALID_PLACEMENT -> "The placement is invalid";
            case NAME_ALREADY_TAKEN -> "Name already taken";
        };
    }
}
