package it.polimi.ingsw.lb03.models.cards.conditions;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.Board;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardBackside;
import it.polimi.ingsw.lb03.models.cards.playable.corners.CardCorner;
import it.polimi.ingsw.lb03.models.cards.playable.corners.CardCorners;
import it.polimi.ingsw.lb03.models.cards.playable.corners.EmptyCardCorner;
import it.polimi.ingsw.lb03.models.exceptions.ForbiddenCardPlacementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CornersCoveredCardPointsConditionTest {

    private Board board;
    private final CardCorner emptyCorner = new EmptyCardCorner();

    private void placeCard(Vector2 position) throws ForbiddenCardPlacementException {
        board.placeCard(
                position,
                new PlayableCardBackside(CardItem.FUNGI,
                        new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner), "",
                        new CardItem[]{CardItem.FUNGI}
                )
        );
    }

    @BeforeEach
    void setUp() throws ForbiddenCardPlacementException {
        board = new Board();

        placeCard(new Vector2(0, 0));
    }

    @Test
    @DisplayName("Assigns the correct amount of points without covering any corner")
    public void testEvaluateWithoutCoveringAnyCorner() {
        CornersCoveredCardPointsCondition condition = new CornersCoveredCardPointsCondition();

        assertEquals(0, condition.evaluate(board, 2));
    }

    @Test
    @DisplayName("Assigns the correct amount of points when covering 1 corner")
    public void testEvaluateWithOneCornerCovered() throws ForbiddenCardPlacementException {
        CornersCoveredCardPointsCondition condition = new CornersCoveredCardPointsCondition();

        // We Place a card on top of 1 corner (the top right one)
        placeCard(new Vector2(1, 1));

        assertEquals(2, condition.evaluate(board, 2));
    }

    @Test
    @DisplayName("Assigns the correct amount of points when covering 2 corners")
    public void testEvaluateWithTwoCornersCovered() throws ForbiddenCardPlacementException {
        CornersCoveredCardPointsCondition condition = new CornersCoveredCardPointsCondition();

        placeCard(new Vector2(1, 1));
        placeCard(new Vector2(1, -1));
        placeCard(new Vector2(2, 0));

        assertEquals(4, condition.evaluate(board, 2));
    }

    @Test
    @DisplayName("Assigns the correct amount of points when covering 3 corners")
    public void testEvaluateWithThreeCornersCovered() throws ForbiddenCardPlacementException {
        CornersCoveredCardPointsCondition condition = new CornersCoveredCardPointsCondition();

        placeCard(new Vector2(1, 1));
        placeCard(new Vector2(1, -1));
        placeCard(new Vector2(2, 2));
        placeCard(new Vector2(3, 1));
        placeCard(new Vector2(2, 0));

        assertEquals(6, condition.evaluate(board, 2));
    }

    @Test
    @DisplayName("Assigns the correct amount of points when covering 4 corners")
    public void testEvaluateWithAllCornersCovered() throws ForbiddenCardPlacementException {
        CornersCoveredCardPointsCondition condition = new CornersCoveredCardPointsCondition();

        placeCard(new Vector2(1, 1));
        placeCard(new Vector2(1, -1));
        placeCard(new Vector2(2, 2));
        placeCard(new Vector2(3, 1));
        placeCard(new Vector2(4, 0));
        placeCard(new Vector2(3, -1));
        placeCard(new Vector2(2, 0));

        assertEquals(8, condition.evaluate(board, 2));
    }
}
