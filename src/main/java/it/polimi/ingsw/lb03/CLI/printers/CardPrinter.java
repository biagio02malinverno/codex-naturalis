package it.polimi.ingsw.lb03.CLI.printers;

import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.cards.playable.corners.CardCorners;

import java.util.Arrays;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.*;

public abstract class CardPrinter {
    /**
     * @param items array of card items
     * @return a string with the items as emojis
     */
    public String itemsToEmoji(CardItem[] items) {
        return Arrays.stream(items).map(CardItem::getEmoji).reduce("", String::concat);
    }

    /**
     * @param corners corners
     * @return a string array with its corners' items as emojis
     */
    String[] cornersToEmojiArray(CardCorners corners) {
        String[] items = new String[4];
        items[0] = corners.getTopLeftCorner().getItem().getEmoji();
        items[1] = corners.getTopRightCorner().getItem().getEmoji();
        items[2] = corners.getBottomRightCorner().getItem().getEmoji();
        items[3] = corners.getBottomLeftCorner().getItem().getEmoji();
        return items;
    }

    /**
     * @param collection items collection
     * @return a string with the items as emojis
     */
    String collectionToEmoji(GameItemsCollection collection) {
        String items = "";
        int i;
        for (i = 0; i < collection.getFungi(); i++) {
            items = items.concat(FUNGI_EMOJI);
        }
        for (i = 0; i < collection.getPlant(); i++) {
            items = items.concat(PLANT_EMOJI);
        }
        for (i = 0; i < collection.getAnimal(); i++) {
            items = items.concat(ANIMAL_EMOJI);
        }
        for (i = 0; i < collection.getInsect(); i++) {
            items = items.concat(INSECT_EMOJI);
        }
        for (i = 0; i < collection.getQuill(); i++) {
            items = items.concat(QUILL_EMOJI);
        }
        for (i = 0; i < collection.getInkwell(); i++) {
            items = items.concat(INKWELL_EMOJI);
        }
        for (i = 0; i < collection.getManuscript(); i++) {
            items = items.concat(MANUSCRIPT_EMOJI);
        }
        return items;
    }

    /**
     * @param collection items collection
     * @return a string array with the items as emojis
     */
    String[] collectionToEmojiArray(GameItemsCollection collection) {
        String[] items = new String[collection.getCollectionLenght()];
        int i = 0;
        int j;
        for (i = 0; i < collection.getFungi(); i++) {
            items[i] = FUNGI_EMOJI;
        }
        j = i;
        for (i = 0; i < collection.getPlant(); i++) {
            items[i + j] = PLANT_EMOJI;
        }
        j = i + j;
        for (i = 0; i < collection.getAnimal(); i++) {
            items[i + j] = ANIMAL_EMOJI;
        }
        j = i + j;
        for (i = 0; i < collection.getInsect(); i++) {
            items[i + j] = INSECT_EMOJI;
        }
        j = i + j;
        for (i = 0; i < collection.getQuill(); i++) {
            items[i + j] = QUILL_EMOJI;
        }
        j = i + j;
        for (i = 0; i < collection.getInkwell(); i++) {
            items[i + j] = INKWELL_EMOJI;
        }
        j = i + j;
        for (i = 0; i < collection.getManuscript(); i++) {
            items[i + j] = MANUSCRIPT_EMOJI;
        }
        return items;
    }

    /**
     * @param points card points
     * @return a string with the points as an emoji
     */
    public String pointsToEmoji(int points) {
        return switch (points) {
            case 1 -> ONE_EMOJI;
            case 2 -> TWO_EMOJI;
            case 3 -> THREE_EMOJI;
            case 4 -> FOUR_EMOJI;
            case 5 -> FIVE_EMOJI;
            default -> null;
        };
    }
}