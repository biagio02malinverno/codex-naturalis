package it.polimi.ingsw.lb03.models.cards.conditions;

import it.polimi.ingsw.lb03.models.Board;

import java.io.Serializable;

public abstract class CardPointsCondition implements Serializable {
    /**
     * Evaluate if the condition is satisfied and returns the number of points to assign to the player
     *
     * @param board the board to evaluate
     * @return the number of points to assign to the player
     */
    public abstract int evaluate(Board board, int points);

    /**
     * @return the type of point condition
     */
    public PointConditionType getConditionType() {
        return null;
    }
    
    public CardArrangement getArrangement() {
        return null;
    }
}
