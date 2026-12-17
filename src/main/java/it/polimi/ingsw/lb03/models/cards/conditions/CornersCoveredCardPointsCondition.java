package it.polimi.ingsw.lb03.models.cards.conditions;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.Board;
import it.polimi.ingsw.lb03.utils.Logger;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * This class represents a condition that assigns points to the player based on the number of corners covered by the last card placed on the board.
 */
public final class CornersCoveredCardPointsCondition extends CardPointsCondition {
    public int evaluate(Board board, int points) {
        Vector2 lastCardCoords = board.getLastCardPosition();
        if (lastCardCoords == null) {
            Logger.log.Warn("No card has been placed on the board yet, 0 points");
            return 0;
        }

        ArrayList<Vector2> possibleNeighboursList = new ArrayList<>(Arrays.asList(
                Vector2.add(lastCardCoords, new Vector2(-1, -1)),
                Vector2.add(lastCardCoords, new Vector2(1, -1)),
                Vector2.add(lastCardCoords, new Vector2(1, 1)),
                Vector2.add(lastCardCoords, new Vector2(-1, 1))
        ));

        int coveredCorners = (int) possibleNeighboursList.stream().filter((pn) -> board.getCards().containsKey(pn)).count();
        Logger.log.Debug(coveredCorners + " corners covered" + " (" + coveredCorners * points + " total points)");
        return coveredCorners * points;
    }

    @Override
    public PointConditionType getConditionType() {
        return PointConditionType.CORNERS_COND;
    }
}
