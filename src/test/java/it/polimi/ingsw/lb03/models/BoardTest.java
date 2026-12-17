package it.polimi.ingsw.lb03.models;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.cards.CardItem;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardBackside;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFrontside;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableGoldCardFrontside;
import it.polimi.ingsw.lb03.models.cards.playable.corners.*;
import it.polimi.ingsw.lb03.models.exceptions.ForbiddenCardPlacementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    private Board board;
    private final CardItem fungiResource = CardItem.FUNGI;
    private final CardItem plantResource = CardItem.PLANT;

    private final ResourceCardCorner fungiCorner = new ResourceCardCorner(fungiResource);
    private final ResourceCardCorner plantCorner = new ResourceCardCorner(plantResource);

    private final CardItem quillObject = CardItem.QUILL;

    private final ObjectCardCorner quillCorner = new ObjectCardCorner(quillObject);

    private final EmptyCardCorner emptyCorner = new EmptyCardCorner();
    private final HiddenCardCorner hiddenCorner = new HiddenCardCorner();

    private void placeFungiBackface(Vector2 position) throws ForbiddenCardPlacementException {
        board.placeCard(
                position,
                new PlayableCardBackside(CardItem.FUNGI,
                        new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner), "",
                        new CardItem[]{CardItem.FUNGI}
                )
        );
    }

    @BeforeEach
    void setUp() {
        // Reset the board after every test
        board = new Board();

    }

    @Test
    @DisplayName("Can place a card in the available positions")
    void testPlaceCard() throws ForbiddenCardPlacementException {
        // (0, 0) Is always an available position
        placeFungiBackface(new Vector2(0, 0));
    }

    @Test
    @DisplayName("Can't place a card in the invalid positions")
    void testPlaceCardInvalid() {
        // (0, 1) is not a valid position
        assertThrows(ForbiddenCardPlacementException.class, () -> placeFungiBackface(new Vector2(0, 1)));
    }

    @Test
    @DisplayName("Card requirements are checked before placing it")
    void testPlaceCardForbidden() throws ForbiddenCardPlacementException {
        PlayableCardFrontside card = new PlayableGoldCardFrontside(CardItem.FUNGI,
                new CardCorners(emptyCorner, emptyCorner, emptyCorner, emptyCorner), "", 1,
                new GameItemsCollection(0, 2, 0, 0)
        );

        // This Card requires 2 Fungi Resources to be placed
        assertThrows(ForbiddenCardPlacementException.class, () -> board.placeCard(
                new Vector2(0, 0),
                card
        ));

        // We place down a card which adds the 2 required fungi resources
        board.placeCard(
                new Vector2(0, 0),
                new PlayableCardFrontside(CardItem.FUNGI,
                        new CardCorners(emptyCorner, emptyCorner, fungiCorner, fungiCorner), ""
                )
        );

        // We should now be able to place the card
        assertDoesNotThrow(() -> board.placeCard(
                new Vector2(1, 1),
                card
        ));
    }

    @Test
    @DisplayName("Can't place a card if the position is already occupied")
    void testPlaceCardOccupied() throws ForbiddenCardPlacementException {
        // We place a card in the (0, 0) position
        placeFungiBackface(new Vector2(0, 0));
        // We try to place another card in the same position
        assertThrows(ForbiddenCardPlacementException.class, () -> placeFungiBackface(new Vector2(0, 0)));
    }

    @Test
    @DisplayName("When placing a new card, the available positions are updated")
    void testPlaceCardAvailablePositions() throws ForbiddenCardPlacementException {
        // We place a card in the (0, 0) position
        // The available positions should be updated
        board.placeCard(
                new Vector2(0, 0),
                new PlayableCardFrontside(
                        CardItem.FUNGI,
                        new CardCorners(emptyCorner, hiddenCorner, emptyCorner, emptyCorner), ""
                )
        );

        // The available positions should be the 4 of the corners of the card except for the hidden one (1,1)
        Set<Vector2> expectedPositions = new HashSet<>(Arrays.asList(
                new Vector2(-1, -1),
                new Vector2(-1, 1),
                new Vector2(1, -1)
        ));

        assertEquals(expectedPositions, board.getAvailablePositions());
    }

    @Test
    @DisplayName("When placing a new card, the items are updated")
    void testPlaceCardResources() throws ForbiddenCardPlacementException {
        // We place a card in the (0, 0) position with 1 Fungi Resource in the top right corner
        board.placeCard(
                new Vector2(0, 0),
                new PlayableCardFrontside(
                        CardItem.FUNGI,
                        new CardCorners(emptyCorner, fungiCorner, emptyCorner, emptyCorner), ""
                )
        );

        // The resource in the top right corner should be added to the board's items
        GameItemsCollection expectedResources = new GameItemsCollection(0, 1, 0, 0);
        assertEquals(expectedResources, board.getItemsHeld());

        // We place a card in the (1, 1) position with 1 Plant Resource in the top right corner and 1 Quill Object in the bottom right corner
        board.placeCard(
                new Vector2(1, 1),
                new PlayableCardFrontside(
                        CardItem.PLANT,
                        new CardCorners(emptyCorner, plantCorner, quillCorner, emptyCorner), ""
                )
        );

        // This card will cover the old fungi resource corner so we expect it to be removed, and the new items to be added
        expectedResources = new GameItemsCollection(0, 0, 0, 1, 0, 0, 1);
        assertEquals(expectedResources, board.getItemsHeld());
    }

    @Test
    @DisplayName("When placing a new card which gives points, the points are updated")
    void testPlaceCardPoints() throws ForbiddenCardPlacementException {
        // We place a card in the (0, 0) position that gives 1 point
        board.placeCard(
                new Vector2(0, 0),
                new PlayableGoldCardFrontside(CardItem.FUNGI,
                        new CardCorners(emptyCorner, emptyCorner, fungiCorner, emptyCorner), "", 1
                )
        );

        assertEquals(1, board.getPoints());
    }
}
