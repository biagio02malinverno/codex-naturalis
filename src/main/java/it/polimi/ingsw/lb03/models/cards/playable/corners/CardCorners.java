package it.polimi.ingsw.lb03.models.cards.playable.corners;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class CardCorners implements Iterable<CardCorner>, Serializable {
    private final CardCorner topLeftCorner;
    private final CardCorner topRightCorner;
    private final CardCorner bottomRightCorner;
    private final CardCorner bottomLeftCorner;
    private static final Vector2[] cornerPositions = new Vector2[]{
            new Vector2(-1, 1),
            new Vector2(1, 1),
            new Vector2(1, -1),
            new Vector2(-1, -1),
    };

    public CardCorners(CardCorner topLeftCorner, CardCorner topRightCorner, CardCorner bottomRightCorner, CardCorner bottomLeftCorner) {
        this.topLeftCorner = topLeftCorner;
        this.topRightCorner = topRightCorner;
        this.bottomRightCorner = bottomRightCorner;
        this.bottomLeftCorner = bottomLeftCorner;
    }

    public CardCorner getTopLeftCorner() {
        return topLeftCorner;
    }

    public CardCorner getTopRightCorner() {
        return topRightCorner;
    }

    public CardCorner getBottomRightCorner() {
        return bottomRightCorner;
    }

    public CardCorner getBottomLeftCorner() {
        return bottomLeftCorner;
    }

    @Override
    public Iterator<CardCorner> iterator() {
        return new CardCornerIterator();
    }

    public List<CardCorner> asList() {
        ArrayList<CardCorner> list = new ArrayList<>();
        this.forEach(list::add);
        return list;
    }

    public Stream<CardCorner> asStream() {
        return asList().stream();
    }

    /**
     * @param condition card corner condition
     * @return the positions of the corners that satisfy the condition
     */
    public List<Vector2> getCornerPositions(Predicate<CardCorner> condition) {
        List<CardCorner> cornerList = this.asList();
        List<Vector2> validPositions = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            if (condition.test(cornerList.get(i)))
                validPositions.add(cornerPositions[i]);
        }

        return validPositions;
    }

    /**
     * @return all corner positions
     */
    public static List<Vector2> getCornerPositions() {
        return Arrays.asList(cornerPositions);
    }


    public class CardCornerIterator implements Iterator<CardCorner> {
        int i = 0;

        @Override
        public boolean hasNext() {
            return (i < 4);
        }

        @Override
        public CardCorner next() {
            CardCorner corner = null;

            switch (i) {
                case 0 -> corner = getTopLeftCorner();
                case 1 -> corner = getTopRightCorner();
                case 2 -> corner = getBottomRightCorner();
                case 3 -> corner = getBottomLeftCorner();
            }

            i++;
            return corner;
        }
    }
}
