package it.polimi.ingsw.lb03.models.messages.toClient;

import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;
import it.polimi.ingsw.lb03.models.cards.playable.StarterCard;
import it.polimi.ingsw.lb03.models.messages.SocketMessage;
import it.polimi.ingsw.lb03.models.messages.SocketMessageType;

import java.util.ArrayList;

/**
 * This message is sent by the server to the client when the game starts
 * It contains all the information the player needs to start playing
 */
public final class GameStartedMessage extends SocketMessage {
    /**
     * The 2 Objectives common to all players
     */
    private final ArrayList<ObjectiveCard> globalObjectives;

    /**
     * The 2 Objectives the player can choose from
     */
    private final ArrayList<ObjectiveCard> choosableObjectives;

    /**
     * The initial hand of the player containing 3 cards
     */
    private final ArrayList<PlayableCard> initialHand;

    private final StarterCard starterCard;

    public GameStartedMessage(ArrayList<ObjectiveCard> globalObjectives, ArrayList<ObjectiveCard> choosableObjectives, ArrayList<PlayableCard> initialHand, StarterCard starterCard) {
        super(SocketMessageType.GAME_STARTED);
        this.globalObjectives = globalObjectives;
        this.choosableObjectives = choosableObjectives;
        this.initialHand = initialHand;
        this.starterCard = starterCard;
    }

    public ArrayList<ObjectiveCard> getGlobalObjectives() {
        return globalObjectives;
    }

    public ArrayList<ObjectiveCard> getChoosableObjectives() {
        return choosableObjectives;
    }

    public ArrayList<PlayableCard> getInitialHand() {
        return initialHand;
    }

    public StarterCard getStarterCard() {
        return starterCard;
    }

    @Override
    public String toString() {
        return "GameStartedMessage{" +
                "globalObjectives=" + globalObjectives +
                ", choosableObjectives=" + choosableObjectives +
                ", initialHand=" + initialHand +
                ", starterCard=" + starterCard +
                '}';
    }
}
