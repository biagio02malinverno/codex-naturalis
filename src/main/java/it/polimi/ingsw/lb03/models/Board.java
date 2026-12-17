package it.polimi.ingsw.lb03.models;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.exceptions.ForbiddenCardPlacementException;
import it.polimi.ingsw.lb03.utils.Logger;

import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents the game board, containing the current state of the board for the Player it belongs to.
 */
public class Board implements Serializable {
    /**
     * The items held by the player, the resources and objects that the player has
     */
    private final GameItemsCollection itemsHeld = new GameItemsCollection();

    /**
     * The cards placed on the board, with their position as the key
     */
    private final HashMap<Vector2, PlayableCardFace> cards = new HashMap<>();

    /**
     * The available positions where a card can be placed, constantly updated when a new card is placed
     * Returned by the server to the client to show the available positions where the player can place a card
     */
    private final Set<Vector2> availablePositions = new HashSet<>();

    /**
     * The invalid positions where a card can't be placed, constantly updated when a new card is placed
     * Used to check if a position is valid or not
     */
    private final Set<Vector2> invalidPositions = new HashSet<>();

    /**
     * The points of the player, updated when a card is placed
     */
    private int points = 0;

    /**
     * The position of the last card placed on the board
     */
    private Vector2 lastCardPosition;

    public Board() {
        // The first card can be placed in the center of the board
        availablePositions.add(new Vector2(0, 0));
    }

    /**
     * Checks if a card can be placed in a certain position on the board and if it can, places it
     * and updates the available and invalid positions
     *
     * @param position The position where the card will be placed
     * @param card     The card that will be placed
     */
    public void placeCard(Vector2 position, PlayableCardFace card) throws ForbiddenCardPlacementException {
        if (!card.areRequirementsSatisfied(itemsHeld)) {
            Logger.log.Debug("Player trying to place a card without the required resources: held resources: " + itemsHeld + ", required resources: " + card.getRequiredResources());
            throw new ForbiddenCardPlacementException("You don't have the required resources to place this card");
        }

        if (!availablePositions.contains(position)) {
            throw new ForbiddenCardPlacementException("You can't place a card in this position");
        }
        this.lastCardPosition = position;
        cards.put(position, card);

        availablePositions.remove(position);

        // Add to invalidPositions all the invalid positions of the new card (the ones where the corners are hidden)
        invalidPositions.addAll(card.getInvalidPlacementCoordinates(position));
        availablePositions.removeAll(invalidPositions);

        // Add to availablePositions all the valid positions of the new card (the ones where the corners are not hidden)
        // Except for the positions where there is already a card or the positions that are already invalid
        card.getValidPlacementsPositions(position).stream()
                .filter(p -> !cards.containsKey(p) && !invalidPositions.contains(p))
                .forEach(availablePositions::add);
        addItems(card);
        removeCoveredItems(position);
        addPoints(card);
    }

    /**
     * Adds the items of the card to the board stats
     *
     * @param card The card that is placed on the board
     */
    private void addItems(PlayableCardFace card) {
        GameItemsCollection cardStats = card.getItems();
        this.itemsHeld.add(cardStats);
    }

    /**
     * Removes the resources that are covered by the new card placed on the board
     * This is used to keep track of the resources that are still available to the player
     *
     * @param position The position where the new card is placed
     */
    private void removeCoveredItems(Vector2 position) {
        List<Vector2> possibleNeighboursCardsPosition = PlayableCardFace.getAllCornersPositions(position);

        for (int i = 0; i < possibleNeighboursCardsPosition.size(); i++) {
            if (!cards.containsKey(possibleNeighboursCardsPosition.get(i)))
                continue;

            PlayableCardFace neighbourCard = cards.get(possibleNeighboursCardsPosition.get(i));
            itemsHeld.remove(neighbourCard.getCornerByIndex((i + 2) % 4).getItem());
        }
    }

    public Vector2 getLastCardPosition() {
        return this.lastCardPosition;
    }

    /**
     * Adds the points of the card to the player's points
     */
    private void addPoints(PlayableCardFace card) {
        points += card.getPoints(this);
    }

    public GameItemsCollection getItemsHeld() {
        return itemsHeld;
    }

    public HashMap<Vector2, PlayableCardFace> getCards() {
        return cards;
    }

    public Set<Vector2> getAvailablePositions() {
        return availablePositions;
    }

    public int getPoints() {
        return points;
    }
}