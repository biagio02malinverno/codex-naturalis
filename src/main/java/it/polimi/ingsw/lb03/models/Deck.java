package it.polimi.ingsw.lb03.models;

import it.polimi.ingsw.lb03.models.cards.Card;
import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import it.polimi.ingsw.lb03.models.cards.playable.GoldCard;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;
import it.polimi.ingsw.lb03.models.cards.playable.ResourceCard;
import it.polimi.ingsw.lb03.models.cards.playable.StarterCard;
import it.polimi.ingsw.lb03.utils.GenerateDeck;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * The deck class is responsible for managing the drawable cards
 * It contains 4 decks, one for each type of card
 * It shuffles the cards and provides a way to draw them
 */
public final class Deck {
    private final DeckIterator<ResourceCard> resourceCardsDeck;
    private final DeckIterator<GoldCard> goldCardDeck;
    private final DeckIterator<StarterCard> starterCardsDeck;
    private final DeckIterator<ObjectiveCard> objectiveCardsDeck;

    public Deck() {
        ArrayList<ResourceCard> resourceCards = GenerateDeck.generateResourceCards();
        ArrayList<GoldCard> goldCards = GenerateDeck.generateGoldCards();
        ArrayList<StarterCard> starterCards = GenerateDeck.generateStarterCards();
        ArrayList<ObjectiveCard> objectiveCards = GenerateDeck.generateObjectiveCards();

        resourceCardsDeck = new DeckIterator<>(resourceCards);
        goldCardDeck = new DeckIterator<>(goldCards);
        starterCardsDeck = new DeckIterator<>(starterCards);
        objectiveCardsDeck = new DeckIterator<>(objectiveCards);
    }

    /**
     * It shuffles a list of cards and returns an iterator to iterate over them
     *
     * @param <T> the type of the cards
     */
    private static class DeckIterator<T extends Card> implements Iterator<T> {
        private final List<T> cards;
        private int index = 0;

        public DeckIterator(List<T> cards) {
            Collections.shuffle(cards);
            this.cards = cards;
        }

        @Override
        public boolean hasNext() {
            return index < cards.size();
        }

        @Override
        public T next() {
            if (!hasNext()) {
                return null;
            }
            return cards.get(index++);
        }

        /**
         * Draws n cards from the deck
         *
         * @param n the number of cards to draw
         * @return a list of n cards
         */
        public ArrayList<T> next(int n) {
            ArrayList<T> drawnCards = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (!hasNext()) {
                    drawnCards.add(null);
                } else {
                    drawnCards.add(cards.get(index++));
                }
            }
            return drawnCards;
        }
    }

    /**
     * Draws a starter card from the deck
     */
    public StarterCard drawStarterCard() {
        return starterCardsDeck.next();
    }

    /**
     * Draws n objective cards from the deck
     *
     * @param n the number of cards to draw
     * @return a list of n objective cards
     */
    public ArrayList<ObjectiveCard> drawObjectiveCards(int n) {
        return objectiveCardsDeck.next(n);
    }

    /**
     * Draws the initial hand of the player
     *
     * @return the initial hand of the player containing 3 cards (2 resource cards and 1 gold card)
     */
    public ArrayList<PlayableCard> drawInitialHand() {
        ArrayList<PlayableCard> initialHand = new ArrayList<>();
        initialHand.add(resourceCardsDeck.next());
        initialHand.add(resourceCardsDeck.next());
        initialHand.add(goldCardDeck.next());
        return initialHand;
    }

    /**
     * @return the 6 drawable cards, 3 gold cards and 3 resource cards
     */
    public ArrayList<PlayableCard> listDrawableCards() {
        ArrayList<PlayableCard> drawableCards = new ArrayList<>();
        drawableCards.add(goldCardDeck.next());
        drawableCards.add(goldCardDeck.next());
        drawableCards.add(goldCardDeck.next());
        drawableCards.add(resourceCardsDeck.next());
        drawableCards.add(resourceCardsDeck.next());
        drawableCards.add(resourceCardsDeck.next());

        return drawableCards;
    }

    /**
     * Replenishes the drawable cards, moving the covered cards to uncovered positions
     *
     * @return the 6 drawable cards, 3 gold cards and 3 resource cards
     */
    public ArrayList<PlayableCard> replaceDrawableCard(ArrayList<PlayableCard> currentDrawableCards, int index) {
        ArrayList<PlayableCard> drawableCards = new ArrayList<>(currentDrawableCards);
        // The player draw a covered card
        if (index == 0) {
            // Gold
            drawableCards.set(index, goldCardDeck.next());
            return drawableCards;
        }
        if (index == 3) {
            // Resource
            drawableCards.set(index, resourceCardsDeck.next());
            return drawableCards;
        }

        // The player draw an uncovered card we replace it with the appropriate covered card
        if (index < 3) {
            // Gold
            drawableCards.set(index, currentDrawableCards.get(0));
            drawableCards.set(0, goldCardDeck.next());
        } else {
            // Resource
            drawableCards.set(index, currentDrawableCards.get(3));
            drawableCards.set(3, resourceCardsDeck.next());
        }
        return drawableCards;
    }
}