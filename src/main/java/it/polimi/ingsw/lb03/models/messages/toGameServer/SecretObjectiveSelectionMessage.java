package it.polimi.ingsw.lb03.models.messages.toGameServer;

import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

/**
 * Message sent from the client to the server to perform the Selection of a Secret ObjectiveCard between the proposed choices
 */
public final class SecretObjectiveSelectionMessage extends SocketMessage {
    private final ObjectiveCard secretObjective;

    public SecretObjectiveSelectionMessage(ObjectiveCard secretObjective) {
        super(SocketMessageType.SECRET_OBJECTIVE_SELECTION);
        this.secretObjective = secretObjective;
    }

    public ObjectiveCard getSecretObjective() {
        return secretObjective;
    }
}
