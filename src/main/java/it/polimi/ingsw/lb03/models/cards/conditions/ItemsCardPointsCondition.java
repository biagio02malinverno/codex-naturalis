package it.polimi.ingsw.lb03.models.cards.conditions;

import it.polimi.ingsw.lb03.models.Board;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.utils.Logger;


/**
 * This class represents a condition that assigns points to the player based on the number of groups of items they have.
 * It can be used with both resources and objects.
 */
public final class ItemsCardPointsCondition extends CardPointsCondition {
    private final GameItemsCollection requiredItems;

    public ItemsCardPointsCondition(GameItemsCollection requiredItems) {
        this.requiredItems = requiredItems;
    }

    public int evaluate(Board board, int points) {
        // We need a copy of the items held by the player
        GameItemsCollection items = new GameItemsCollection();
        items.add(board.getItemsHeld());

        // We count how many groups of objects the player has
        int groups = 0;
        while (items.getManuscript() >= requiredItems.getManuscript() &&
                items.getInkwell() >= requiredItems.getInkwell() &&
                items.getQuill() >= requiredItems.getQuill() &&
                items.getFungi() >= requiredItems.getFungi() &&
                items.getPlant() >= requiredItems.getPlant() &&
                items.getAnimal() >= requiredItems.getAnimal() &&
                items.getInsect() >= requiredItems.getInsect()
        ) {
            // We remove the group of items from the itemsHeld to avoid counting it again
            items.remove(requiredItems);
            groups++;
        }

        Logger.log.Debug(groups + " groups of objects" + " (" + groups * points + " total points)");
        return groups * points;
    }

    @Override
    public PointConditionType getConditionType() {
        // For objective cards purposes
        if (requiredItems.getAnimal() == 3) {
            return PointConditionType.ANIMAL_COND;
        } else if (requiredItems.getFungi() == 3) {
            return PointConditionType.FUNGI_COND;
        } else if (requiredItems.getInsect() == 3) {
            return PointConditionType.INSECT_COND;
        } else if (requiredItems.getPlant() == 3) {
            return PointConditionType.PLANT_COND;
        } else if (requiredItems.getManuscript() == 2) {
            return PointConditionType.MANUSCRIPT_COND;
        } else if (requiredItems.getInkwell() == 2) {
            return PointConditionType.INKWELL_COND;
        } else if (requiredItems.getQuill() == 2) {
            return PointConditionType.QUILL_COND;
        } else if (requiredItems.getManuscript() == 1 && requiredItems.getQuill() == 1 && requiredItems.getInkwell() == 1) {
            return PointConditionType.OBJECTS_COND;
        }
        // For gold cards purposes
        else if (requiredItems.getInkwell() == 1 && requiredItems.getQuill() == 0) {
            return PointConditionType.INKWELL_COND;
        } else if (requiredItems.getQuill() == 1 && requiredItems.getManuscript() == 0) {
            return PointConditionType.QUILL_COND;
        } else if (requiredItems.getManuscript() == 1 && requiredItems.getInkwell() == 0) {
            return PointConditionType.MANUSCRIPT_COND;
        }
        return null;
    }
}
