package it.polimi.ingsw.lb03.models.cards.conditions;

import it.polimi.ingsw.lb03.models.Board;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemsCardPointsConditionTest {
    @Test
    @DisplayName("Assigns the correct amount of points for objects")
    public void testEvaluateWithObjects() {
        int points;
        Board board = new Board();
        ItemsCardPointsCondition condition = new ItemsCardPointsCondition(new GameItemsCollection(0, 0, 0, 0, 2, 0, 0));

        // We have 0 inkwells
        points = condition.evaluate(board, 2);
        assertEquals(0, points);

        // We have 2 inkwells
        board.getItemsHeld().addInkwell(2);
        points = condition.evaluate(board, 2);
        assertEquals(2, points);

        // We have 4 inkwells
        board.getItemsHeld().addInkwell(2);
        points = condition.evaluate(board, 2);
        assertEquals(4, points);

        // We have 5 inkwells
        board.getItemsHeld().addInkwell(1);
        points = condition.evaluate(board, 2);
        assertEquals(4, points);

        // Check that the condition evaluation did not modify the items held by the player
        assertEquals(5, board.getItemsHeld().getInkwell());
    }

    @Test
    @DisplayName("Assigns the correct amount of points for resources")
    public void testEvaluateWithResources() {
        int points;
        Board board = new Board();
        ItemsCardPointsCondition condition = new ItemsCardPointsCondition(
                new GameItemsCollection(0, 3, 0, 0, 0, 0, 0)
        );

        // We have 0 fungi
        points = condition.evaluate(board, 2);
        assertEquals(0, points);

        // We have 3 fungi
        board.getItemsHeld().addFungi(3);
        points = condition.evaluate(board, 2);
        assertEquals(2, points);

        // We have 6 fungi
        board.getItemsHeld().addFungi(3);
        points = condition.evaluate(board, 2);
        assertEquals(4, points);

        // We have 7 fungi
        board.getItemsHeld().addFungi(1);
        points = condition.evaluate(board, 2);
        assertEquals(4, points);
    }
}
