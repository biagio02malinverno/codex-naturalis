package it.polimi.ingsw.lb03.models.cards.playable;

import it.polimi.ingsw.lb03.models.Board;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.conditions.CardPointsCondition;
import it.polimi.ingsw.lb03.models.cards.conditions.PointConditionType;
import it.polimi.ingsw.lb03.models.cards.playable.corners.CardCorners;

public final class PlayableGoldCardFrontside extends PlayableCardFrontside {
    /**
     * The resources required to play this card
     * This is a GameStatsCollection where only the resources are set
     */
    private final GameItemsCollection requiredResources;

    /**
     * The points that the player will get when playing this card
     * If a condition is present, this value will be multiplied by the condition result
     */
    private final int points;

    /**
     * The points condition for this card
     */
    private final CardPointsCondition pointsCondition;

    /**
     * Constructor to create a PlayableGoldCardFrontside for a ResourceCard which also gives points
     *
     * @param corners   the corners of the card
     * @param imagePath the path to the image of the card
     * @param points    the points that the player will get when playing this card
     */
    public PlayableGoldCardFrontside(CardItem resourceType, CardCorners corners, String imagePath, int points) {
        super(resourceType, corners, imagePath);
        this.points = points;
        this.requiredResources = null;
        this.pointsCondition = null;
    }

    /**
     * Constructor to create a PlayableGoldCardFrontside that matches the requirements of a GoldCard without points condition
     *
     * @param corners           the corners of the card
     * @param imagePath         the path to the image of the card
     * @param requiredResources the resources required to play this card
     * @param points            the points that the player will get when playing this card
     */
    public PlayableGoldCardFrontside(CardItem resourceType, CardCorners corners, String imagePath, int points, GameItemsCollection requiredResources) {
        super(resourceType, corners, imagePath);
        this.requiredResources = requiredResources;
        this.points = points;
        this.pointsCondition = null;
    }

    /**
     * Constructor to create a PlayableGoldCardFrontside that matches the requirements of a GoldCard with points condition
     *
     * @param corners           the corners of the card
     * @param imagePath         the path to the image of the card
     * @param requiredResources the resources required to play this card
     * @param points            the points that the player will get, considering the points condition
     * @param pointsCondition   the points condition for this card
     */
    public PlayableGoldCardFrontside(CardItem resourceType, CardCorners corners, String imagePath, int points, GameItemsCollection requiredResources, CardPointsCondition pointsCondition) {
        super(resourceType, corners, imagePath);
        this.requiredResources = requiredResources;
        this.points = points;
        this.pointsCondition = pointsCondition;
    }

    /**
     * Checks if the current board stats satisfy the requirements of this card
     *
     * @param boardStats the current board stats
     * @return true if the requirements are satisfied, false otherwise
     */
    public boolean areRequirementsSatisfied(GameItemsCollection boardStats) {
        if (requiredResources == null) return true;
        return boardStats.containsResources(requiredResources);
    }

    /**
     * Returns the points that the player will get when playing this card
     *
     * @param board the board to evaluate the points condition (if present)
     * @return the number of points to assign to the player
     */
    public int getPoints(Board board) {
        return pointsCondition != null ? pointsCondition.evaluate(board, this.points) : this.points;
    }

    /**
     * Returns the points on the card, not the points that the player will get
     */
    public int getCardPoints() {
        return this.points;
    }


    public GameItemsCollection getRequiredResources() {
        return requiredResources;
    }

    public PointConditionType getConditionAsType() {
        if (pointsCondition == null) {
            return PointConditionType.NO_COND;
        }
        return pointsCondition.getConditionType();
    }

    @Override
    public boolean isGold() {
        return true;
        //return requiredResources != null;
    }

}
