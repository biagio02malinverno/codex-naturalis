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

public class ArrangementCardPointsConditionTest {
    private Board board;
    private final CardCorner emptyCorner = new EmptyCardCorner();

    private void placeCard(CardItem resourceType, Vector2 position) throws ForbiddenCardPlacementException {
        board.placeCard(
                position,
                new PlayableCardBackside(resourceType,
                        new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner), "",
                        new CardItem[]{CardItem.FUNGI}
                )
        );
    }

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    @DisplayName("Assigns the correct amount of points for right diagonal arrangement")
    public void testEvaluateRightDiagonal() throws ForbiddenCardPlacementException {
        ArrangementCardPointsCondition condition = new ArrangementCardPointsCondition(CardArrangement.FUNGI_RIGHT_DIAG);
        Vector2 startingPoint = new Vector2(0, 0);

        placeCard(CardItem.FUNGI, startingPoint);

        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.FUNGI, new Vector2(1, 1));

        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.FUNGI, new Vector2(2, 2));
        placeCard(CardItem.FUNGI, new Vector2(3, 3));

        assertEquals(3, condition.evaluate(board, 3));

        placeCard(CardItem.FUNGI, new Vector2(-1, -1));

        assertEquals(3, condition.evaluate(board, 3));

        placeCard(CardItem.FUNGI, new Vector2(-2, -2));

        assertEquals(6, condition.evaluate(board, 3));

        // Using ANIMAL instead of FUNGI, those should not be counted
        placeCard(CardItem.ANIMAL, new Vector2(4, 4));
        placeCard(CardItem.ANIMAL, new Vector2(5, 5));
        placeCard(CardItem.ANIMAL, new Vector2(6, 6));

        assertEquals(6, condition.evaluate(board, 3));
    }

    @Test
    @DisplayName("Assigns the correct amount of points for left diagonal arrangement")
    public void testEvaluateLeftDiagonal() throws ForbiddenCardPlacementException {
        ArrangementCardPointsCondition condition = new ArrangementCardPointsCondition(CardArrangement.PLANT_LEFT_DIAG);
        Vector2 startingPoint = new Vector2(0, 0);

        placeCard(CardItem.PLANT, startingPoint);

        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.PLANT, new Vector2(-1, 1));

        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.PLANT, new Vector2(-2, 2));
        placeCard(CardItem.PLANT, new Vector2(-3, 3));

        assertEquals(3, condition.evaluate(board, 3));

        placeCard(CardItem.PLANT, new Vector2(1, -1));

        assertEquals(3, condition.evaluate(board, 3));

        placeCard(CardItem.PLANT, new Vector2(2, -2));
        placeCard(CardItem.PLANT, new Vector2(3, -3));

        assertEquals(6, condition.evaluate(board, 3));

        // Using ANIMAL instead of PLANT, those should not be counted
        placeCard(CardItem.ANIMAL, new Vector2(4, -4));
        placeCard(CardItem.ANIMAL, new Vector2(5, -5));
        placeCard(CardItem.ANIMAL, new Vector2(6, -6));

        assertEquals(6, condition.evaluate(board, 3));
    }

    @Test
    @DisplayName("Assigns the correct amount of points for animal pattern arrangement")
    public void testEvaluateAnimalPattern() throws ForbiddenCardPlacementException {
        ArrangementCardPointsCondition condition = new ArrangementCardPointsCondition(CardArrangement.ANIMAL_PATTERN);

        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.ANIMAL, new Vector2(0, 0));
        placeCard(CardItem.PLANT, new Vector2(1, 1));
        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.ANIMAL, new Vector2(0, 2));
        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.FUNGI, new Vector2(1, 3));
        assertEquals(3, condition.evaluate(board, 3));
    }

    @Test
    @DisplayName("Assigns the correct amount of points for fungi pattern arrangement")
    public void testEvaluateFungiPattern() throws ForbiddenCardPlacementException {
        ArrangementCardPointsCondition condition = new ArrangementCardPointsCondition(CardArrangement.FUNGI_PATTERN);

        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.FUNGI, new Vector2(0, 0));
        placeCard(CardItem.ANIMAL, new Vector2(1, -1));
        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.FUNGI, new Vector2(0, -2));
        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.PLANT, new Vector2(1, -3));
        assertEquals(3, condition.evaluate(board, 3));
    }

    @Test
    @DisplayName("Assigns the correct amount of points for plant pattern arrangement")
    public void testEvaluatePlantPattern() throws ForbiddenCardPlacementException {
        ArrangementCardPointsCondition condition = new ArrangementCardPointsCondition(CardArrangement.PLANT_PATTERN);

        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.PLANT, new Vector2(0, 0));
        placeCard(CardItem.ANIMAL, new Vector2(1, -1));
        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.PLANT, new Vector2(0, -2));
        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.INSECT, new Vector2(-1, -3));
        assertEquals(3, condition.evaluate(board, 3));
    }

    @Test
    @DisplayName("Assigns the correct amount of points for insect pattern arrangement")
    public void testEvaluateInsectPattern() throws ForbiddenCardPlacementException {
        ArrangementCardPointsCondition condition = new ArrangementCardPointsCondition(CardArrangement.INSECT_PATTERN);

        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.INSECT, new Vector2(0, 0));
        placeCard(CardItem.PLANT, new Vector2(1, 1));
        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.INSECT, new Vector2(0, 2));
        assertEquals(0, condition.evaluate(board, 3));

        placeCard(CardItem.ANIMAL, new Vector2(-1, 3));
        assertEquals(3, condition.evaluate(board, 3));
    }
}

