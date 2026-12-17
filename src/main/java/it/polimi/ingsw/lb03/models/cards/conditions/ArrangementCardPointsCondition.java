package it.polimi.ingsw.lb03.models.cards.conditions;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.Board;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.utils.Logger;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 * This class represents a condition that assigns points to the player based on the arrangement of the cards on the board.
 * The arrangement can be a diagonal of 3 cards of the same type or a pattern of 3 cards of different types.
 */
public final class ArrangementCardPointsCondition extends CardPointsCondition {

    /**
     * The direction of a diagonal
     */
    private enum DiagonalDirection {
        RIGHT, LEFT
    }

    /**
     * The direction of a pattern
     */
    private enum PatternDirection {
        UP, DOWN
    }

    private final CardArrangement arrangement;

    public ArrangementCardPointsCondition(CardArrangement arrangement) {
        this.arrangement = arrangement;
    }

    /**
     * Checks if the diagonal is valid, i.e. if it contains 3 consecutive cards of the same type and they've not been visited yet
     *
     * @param cards         The cards on the board
     * @param visited       The cards that have already been visited
     * @param dir           The direction of the diagonal
     * @param startingPoint The position of the first card in the diagonal
     * @param resourceType  The resource type of the cards in the diagonal
     * @return True if the diagonal is valid, false otherwise
     */
    private boolean isDiagonalValid(HashMap<Vector2, PlayableCardFace> cards, HashMap<Vector2, PlayableCardFace> visited, DiagonalDirection dir, Vector2 startingPoint, CardItem resourceType) {
        int consecutiveCards = 0;
        Vector2 currentPoint = startingPoint;
        // If we exceed the number of cards in the diagonal, we stop
        int DIAG_SIZE = 3;
        while (
                cards.containsKey(currentPoint) && // If the card is not on the board, we stop
                        !visited.containsKey(currentPoint) && // If the card has already been visited, we stop
                        consecutiveCards < DIAG_SIZE && // If we have already found 3 consecutive cards, we stop
                        cards.get(currentPoint).getResourceType() == resourceType // If the card is not of the same type, we stop
        ) {
            consecutiveCards++;
            visited.put(currentPoint, cards.get(currentPoint));
            switch (dir) {
                // Since we're moving diagonally starting from the top card, we have to move in the opposite direction
                case RIGHT -> currentPoint = Vector2.add(currentPoint, new Vector2(-1, -1));
                case LEFT -> currentPoint = Vector2.add(currentPoint, new Vector2(1, -1));
            }
        }
        return consecutiveCards == DIAG_SIZE;
    }

    /**
     * Checks if the pattern is valid, i.e. if it contains 2 cards, one above / below the other and one to the left / right of the middle card
     *
     * @param cards                The cards on the board
     * @param visited              The cards that have already been visited
     * @param startingPoint        The position of the first card in the pattern
     * @param patternDir           The direction of the pattern
     * @param resourceType         The resource type of the first and middle card
     * @param lastCardDir          The direction of the last card
     * @param lastCardResourceType The resource type of the last card
     * @return True if the pattern is valid, false otherwise
     */
    private boolean isValidPattern(HashMap<Vector2, PlayableCardFace> cards, HashMap<Vector2, PlayableCardFace> visited, Vector2 startingPoint, PatternDirection patternDir, CardItem resourceType, DiagonalDirection lastCardDir, CardItem lastCardResourceType) {
        if (!cards.containsKey(startingPoint) || visited.containsKey(startingPoint)) {
            return false;
        }

        Vector2 middleCard = null;
        switch (patternDir) {
            case UP -> {
                Vector2 above = Vector2.add(startingPoint, new Vector2(0, 2));
                if (!cards.containsKey(above) || visited.containsKey(startingPoint) || cards.get(above).getResourceType() != resourceType) {
                    return false;
                }
                middleCard = above;
            }
            case DOWN -> {
                Vector2 below = Vector2.add(startingPoint, new Vector2(0, -2));
                if (!cards.containsKey(below) || visited.containsKey(startingPoint) || cards.get(below).getResourceType() != resourceType) {
                    return false;
                }
                middleCard = below;
            }
        }

        Vector2 lastCard = null;
        if (lastCardDir == DiagonalDirection.LEFT && patternDir == PatternDirection.UP) {
            lastCard = Vector2.add(middleCard, new Vector2(-1, 1));
        } else if (lastCardDir == DiagonalDirection.RIGHT && patternDir == PatternDirection.UP) {
            lastCard = Vector2.add(middleCard, new Vector2(1, 1));
        } else if (lastCardDir == DiagonalDirection.LEFT && patternDir == PatternDirection.DOWN) {
            lastCard = Vector2.add(middleCard, new Vector2(-1, -1));
        } else if (lastCardDir == DiagonalDirection.RIGHT && patternDir == PatternDirection.DOWN) {
            lastCard = Vector2.add(middleCard, new Vector2(1, -1));
        }

        if (lastCard == null || !cards.containsKey(lastCard) || visited.containsKey(lastCard) || cards.get(lastCard).getResourceType() != lastCardResourceType) {
            return false;
        }

        visited.put(startingPoint, cards.get(startingPoint));
        visited.put(middleCard, cards.get(middleCard));
        visited.put(lastCard, cards.get(lastCard));
        return true;
    }

    /**
     * Finds the number of valid diagonal groups of the specified resource type
     *
     * @param cards        The cards on the board
     * @param resourceType The resource type to look for
     * @param dir          The direction of the diagonal
     * @return The number of valid diagonal groups
     */
    private int findDiagonalGroups(HashMap<Vector2, PlayableCardFace> cards, CardItem resourceType, DiagonalDirection dir) {
        HashMap<Vector2, PlayableCardFace> visited = new HashMap<>();
        // We need to reverse the order of the positions to start from the top left corner
        List<Vector2> orderedPositions = cards.keySet().stream().sorted(Collections.reverseOrder()).toList();

        return (int) orderedPositions.stream()
                .filter((p) -> cards.get(p).getResourceType() == resourceType && isDiagonalValid(cards, visited, dir, p, resourceType))
                .count();
    }

    /**
     * Finds the number of valid pattern groups for the specified resource types
     *
     * @param cards                The cards on the board
     * @param resourceType         The resource type of the first and middle card
     * @param lastCardResourceType The resource type of the last card
     * @param patternDir           The direction of the pattern
     * @param lastCardDir          The direction of the last card
     * @return The number of valid pattern groups
     */
    private int findPatternGroups(HashMap<Vector2, PlayableCardFace> cards, CardItem resourceType, CardItem lastCardResourceType, PatternDirection patternDir, DiagonalDirection lastCardDir) {
        HashMap<Vector2, PlayableCardFace> visited = new HashMap<>();
        // We need to reverse the order of the positions to start from the top left corner
        List<Vector2> orderedPositions = cards.keySet().stream().sorted(Collections.reverseOrder()).toList();

        return (int) orderedPositions.stream()
                .filter((p) -> cards.get(p).getResourceType() == resourceType && isValidPattern(cards, visited, p, patternDir, resourceType, lastCardDir, lastCardResourceType))
                .count();
    }


    @Override
    public int evaluate(Board board, int points) {
        int validGroups = 0;
        switch (arrangement) {
            case FUNGI_RIGHT_DIAG ->
                    validGroups = findDiagonalGroups(board.getCards(), CardItem.FUNGI, DiagonalDirection.RIGHT);
            case ANIMAL_RIGHT_DIAG ->
                    validGroups = findDiagonalGroups(board.getCards(), CardItem.ANIMAL, DiagonalDirection.RIGHT);
            case PLANT_LEFT_DIAG ->
                    validGroups = findDiagonalGroups(board.getCards(), CardItem.PLANT, DiagonalDirection.LEFT);
            case INSECT_LEFT_DIAG ->
                    validGroups = findDiagonalGroups(board.getCards(), CardItem.INSECT, DiagonalDirection.LEFT);
            case FUNGI_PATTERN ->
                    validGroups = findPatternGroups(board.getCards(), CardItem.FUNGI, CardItem.PLANT, PatternDirection.DOWN, DiagonalDirection.RIGHT);
            case PLANT_PATTERN ->
                    validGroups = findPatternGroups(board.getCards(), CardItem.PLANT, CardItem.INSECT, PatternDirection.DOWN, DiagonalDirection.LEFT);
            case ANIMAL_PATTERN ->
                    validGroups = findPatternGroups(board.getCards(), CardItem.ANIMAL, CardItem.FUNGI, PatternDirection.UP, DiagonalDirection.RIGHT);
            case INSECT_PATTERN ->
                    validGroups = findPatternGroups(board.getCards(), CardItem.INSECT, CardItem.ANIMAL, PatternDirection.UP, DiagonalDirection.LEFT);
        }

        Logger.log.Debug(arrangement + " valid groups: " + validGroups + " (" + validGroups * points + " total points)");
        return validGroups * points;
    }

    public CardArrangement getArrangement() {
        return arrangement;
    }

    @Override
    public PointConditionType getConditionType() {
        return PointConditionType.ARRANGEMENT_COND;
    }
}
