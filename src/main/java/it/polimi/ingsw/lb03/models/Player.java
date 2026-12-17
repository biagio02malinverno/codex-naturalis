package it.polimi.ingsw.lb03.models;

import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;

import java.io.Serializable;
import java.util.ArrayList;

public final class Player implements Serializable {

    private String name;
    private Board board = new Board();
    private ArrayList<ObjectiveCard> choosableObjectives;
    private ObjectiveCard secretObjective;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Board getBoard() {
        return board;
    }

    public void setChoosableObjectives(ArrayList<ObjectiveCard> choosableObjectives) {
        this.choosableObjectives = choosableObjectives;
    }

    /**
     * Choose the secret objective for the player from the list of choosable objectives
     *
     * @param objective the objective to choose
     */
    public void chooseObjective(ObjectiveCard objective) {
        secretObjective = objective;
    }

    public ObjectiveCard getSecretObjective() {
        return secretObjective;
    }

    public int getPoints() {
        return this.getBoard().getPoints();
    }
}
