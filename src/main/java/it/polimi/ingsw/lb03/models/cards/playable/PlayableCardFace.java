package it.polimi.ingsw.lb03.models.cards.playable;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.Board;
import it.polimi.ingsw.lb03.models.GameItemsCollection;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.corners.CardCorner;
import it.polimi.ingsw.lb03.models.cards.playable.corners.CardCorners;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.*;

public abstract class PlayableCardFace implements Serializable {
    private final String imagePath;
    private final CardItem resourceType;
    CardCorners corners;

    public PlayableCardFace(CardItem resourceType, CardCorners corners, String imagePath) {
        // StarterCards can have null resourceType
        if (resourceType != null && !resourceType.isResource()) {
            throw new IllegalArgumentException("The resource type must be a resource");
        }
        this.corners = corners;
        this.imagePath = imagePath;
        this.resourceType = resourceType;
    }

    /**
     * @return GameItemsCollection containing the items of the card
     */
    public abstract GameItemsCollection getItems();

    /**
     * @return the image path of the card
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * @return the resources of the card, the animals, plants, fungi or insects that the card contains (if any) from the corners
     */
    protected GameItemsCollection getItemsFromCorners() {
        GameItemsCollection resources = new GameItemsCollection();
        corners.forEach(r -> resources.add(r.getItem()));
        return resources;
    }

    /**
     * Checks if the current board stats satisfy the requirements of this card
     * Requirements are set only in GoldCards
     *
     * @param boardStats the current board stats
     * @return true if the requirements are satisfied, false otherwise
     */
    public boolean areRequirementsSatisfied(GameItemsCollection boardStats) {
        return true;
    }

    /**
     * Returns the resources required to play this card
     * This is only used if the card has requirements
     *
     * @return GameItemsCollection containing the resources required to play this card
     */
    public GameItemsCollection getRequiredResources() {
        // No requirements by default
        return new GameItemsCollection();
    }

    /**
     * Returns the points that the player will get when playing this card
     * This is only used if the card doesn't have any points condition
     *
     * @param board the board to evaluate the points condition (if present)
     * @return the number of points to assign to the player
     */
    public int getPoints(Board board) {
        return 0;
    }

    /**
     * Returns the coordinates where the player can place a card based on the state of corners,
     * if a corner is hidden we can not place a card nearby
     *
     * @return List containing the coordinates where the player can place a card
     */
    public List<Vector2> getValidPlacementsPositions(Vector2 cardPosition) {
        return corners.getCornerPositions(c -> !c.isHidden()).stream()
                .map(v -> Vector2.add(cardPosition, v))
                .collect(Collectors.toList());
    }


    public static List<Vector2> getAllCornersPositions(Vector2 cardPosition) {
        return CardCorners.getCornerPositions().stream()
                .map(v -> Vector2.add(cardPosition, v))
                .collect(Collectors.toList());
    }

    /**
     * Returns the coordinates where the player can not place a card based on the state of corners, if a corner is hidden we can not place a card nearby
     * This is the opposite of getValidPlacementsCoordinates
     *
     * @param cardPosition the position of the card on the board
     * @return List containing the coordinates where the player can not place a card
     */
    public List<Vector2> getInvalidPlacementCoordinates(Vector2 cardPosition) {
        return corners.getCornerPositions(CardCorner::isHidden).stream()
                .map(v -> Vector2.add(cardPosition, v))
                .collect(Collectors.toList());
    }

    public CardCorner getCornerByIndex(int index) {
        return corners.asList().get(index);
    }

    public CardItem getResourceType() {
        return resourceType;
    }


    public String[] getCornersAsEmojis() {
        String[] emojis = new String[4];
        for (int i = 0; i < 4; i++) {
            if (this.getCornerByIndex(i).isHidden()) {
                emojis[i] = HIDDEN_CORNER_EMOJI;
            } else if (this.getCornerByIndex(i).getItem() == null) {
                emojis[i] = " ";
            } else emojis[i] = switch (this.getCornerByIndex(i).getItem()) {
                case FUNGI -> FUNGI_EMOJI;
                case INSECT -> INSECT_EMOJI;
                case PLANT -> PLANT_EMOJI;
                case ANIMAL -> ANIMAL_EMOJI;
                case QUILL -> QUILL_EMOJI;
                case INKWELL -> INKWELL_EMOJI;
                case MANUSCRIPT -> MANUSCRIPT_EMOJI;
            };
        }
        return emojis;
    }

    public String getCardColor() {
        String color;
        if (resourceType == null) {
            // Starter Cards can have null resourceType
            color = RESET_COLOR;
        } else {
            color = resourceType.getColor();
        }
        return color;
    }
}
