package it.polimi.ingsw.lb03.models.cards.objective;

import it.polimi.ingsw.lb03.models.Board;
import it.polimi.ingsw.lb03.models.cards.Card;
import it.polimi.ingsw.lb03.models.cards.conditions.CardArrangement;
import it.polimi.ingsw.lb03.models.cards.conditions.CardPointsCondition;
import it.polimi.ingsw.lb03.models.cards.conditions.PointConditionType;

public final class ObjectiveCard extends Card {
    private final int points;
    private CardPointsCondition pointsCondition;
    private final String frontImagePath;
    private final String backImagePath = "back_objective.png";

    public ObjectiveCard(String frontImagePath, int points, CardPointsCondition pointsCondition) {
        this.frontImagePath = frontImagePath;
        this.points = points;
        this.pointsCondition = pointsCondition;
    }

    /**
     * Returns the points that the player will get when playing this card
     *
     * @param board the board to evaluate the points condition
     * @return the number of points to assign to the player
     */
    public int getPoints(Board board) {
        return pointsCondition.evaluate(board, points);
    }

    /**
     * Returns the points on the card, not the points that the player will get
     */
    public int getCardPoints() {
        return this.points;
    }

    @Override
    public String getFrontImagePath() {
        return frontImagePath;
    }

    @Override
    public String getBackImagePath() {
        return backImagePath;
    }

    public PointConditionType getConditionAsType() {
        return pointsCondition.getConditionType();
    }

    public CardArrangement getArrangement() {
        return pointsCondition.getArrangement();
    }
}
