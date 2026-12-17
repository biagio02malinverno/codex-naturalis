package it.polimi.ingsw.lb03.models.messages;

public enum SocketMessageType {
    ERROR,
    PING,
    PONG,
    DISCONNECTION,
    PRESENCE,
    AUTH,
    PLACE_CARD,
    CARD_PLACEMENT_ACCEPTED,
    BOARD_UPDATE,
    NEXT_TURN,
    NEW_GAME,
    MATCHES_LIST,
    GAME_CREATED,
    GAME_STARTED,
    SECRET_OBJECTIVE_SELECTION,
    LAST_ROUND,
    GAME_ENDED,
    DRAW_CARD,
    DRAWABLE_CARDS_UPDATE,
}
