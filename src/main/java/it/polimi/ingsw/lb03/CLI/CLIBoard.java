package it.polimi.ingsw.lb03.CLI;

import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.utils.Logger;

import java.util.ArrayList;
import java.util.Arrays;

import static it.polimi.ingsw.lb03.CLI.CLIUtil.RESET_COLOR;

public class CLIBoard {
    private int rows;
    private int cols;
    private PlayableCardFace[][] grid;
    private ArrayList<Vector2> availablePositions = new ArrayList<>();
    private ArrayList<Vector2> cardsPositions = new ArrayList<>();

    /**
     * @param Card the starter card
     */
    public CLIBoard(PlayableCardFace Card) {
        this.rows = 5;
        this.cols = 5;
        this.grid = new PlayableCardFace[rows][cols];
        initializeGrid(Card);
    }

    /**
     * When the board reaches grid's borderd, expands the grid
     *
     * @param oldGrid   the old grid
     * @param maxX,maxY the new grid's dimensions
     * @return the new expanded grid
     */
    private PlayableCardFace[][] setNewMaxBoard(PlayableCardFace[][] oldGrid, int maxX, int maxY) {
        PlayableCardFace[][] newGrid = new PlayableCardFace[maxX][maxY];
        for (int i = 0; i < maxX; i++) {
            for (int j = 0; j < maxY; j++) {
                newGrid[i][j] = null;
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (oldGrid[i][j] != null) {
                    newGrid[i + 1][j + 1] = oldGrid[i][j];
                }
            }
        }
        return newGrid;
    }

    /**
     * Creates the grid for this board
     *
     * @param Card this grid's starter card face
     */
    private void initializeGrid(PlayableCardFace Card) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = null;
            }
        }
        grid[rows / 2][cols / 2] = Card;
    }

    /**
     * Prints the board as a grid with coordinate axis and a simplified version of the cards showing their color
     */
    public void printBoard() {
        System.out.print("|\t\t|\t");
        for (int i = 0; i < cols; i++) {
            System.out.print("|\t" + (i - cols / 2) + "\t|\t");
        }
        System.out.println();
        for (int i = 0; i < rows; i++) {
            System.out.print("|\t" + -(i - rows / 2) + "\t|\t");

            for (int j = 0; j < cols; j++) {
                int y = -(i - rows / 2);
                int x = j - cols / 2;
                int t = 0;
                if (grid[i][j] != null) {
                    System.out.print("|" + grid[i][j].getCardColor() + " █████ " + RESET_COLOR + "|\t");
                    t = 1;
                }
                if (grid[i][j] == null) {
                    for (Vector2 availablePosition : availablePositions) {
                        if (availablePosition.x == x && availablePosition.y == y) {
                            System.out.print("  (" + x + "," + y + ") \t");
                            t = 1;
                            break;

                        }
                    }
                }
                if (t == 0) {
                    System.out.print("\t\t\t");
                }
            }

            System.out.println();
        }
    }

    /**
     * Removes a card from the board
     *
     * @param position card's coordinates
     */
    public void removeCardFromGrid(Vector2 position) {
        int x = (int) position.y;
        int y = (int) position.x;
        x = -x + rows / 2;
        y = y + cols / 2;
        if ((x % 2 == 0 && y % 2 == 0) || (x % 2 == 1 && y % 2 == 1)) {
            grid[x][y] = null;
        } else {
            Logger.log.Warn("Could not delete the card from the CLI Board");
        }
    }

    /**
     * Adds the newly placed card to the board
     *
     * @param position card's coordinates
     * @param Card     added card
     */
    public void addCardToGrid(PlayableCardFace Card, Vector2 position) {
        int x = (int) position.y;
        int y = (int) position.x;
        x = -x + rows / 2;
        y = y + cols / 2;
        if (x + 1 >= rows || y + 1 >= cols || x - 1 <= 0 || y - 1 <= 0) {
            x += 1;
            y += 1;
            grid = setNewMaxBoard(grid, rows + 2, cols + 2);
            rows += 2;
            cols += 2;
        }
        if ((x % 2 == 0 && y % 2 == 0) || (x % 2 == 1 && y % 2 == 1)) {
            grid[x][y] = Card;
        } else {
            Logger.log.Warn("Could not place the card in the CLI Board");
        }
    }

    /**
     * When a card is placed, updates availablePosition removing the previous ones
     *
     * @param availablePositions new set of available positions
     */
    public void updateAvailablePositions(Vector2[] availablePositions) {
        this.availablePositions.clear();
        this.availablePositions.addAll(Arrays.asList(availablePositions));
    }

    /**
     * When a card is placed, adds its coordinates to cardsPositions
     *
     * @param cardPosition position where this card has been placed
     */
    public void addCardsPositions(Vector2 cardPosition) {
        this.cardsPositions.add(cardPosition);
    }

    /**
     * When the controller receives an "undo placement" error message, removes its coordinates from cardPositions
     *
     * @param cardPosition position of the card that needs to be removed
     */
    public void removeCardsPositions(Vector2 cardPosition) {
        for (Vector2 i : cardsPositions) {
            if (i.equals(cardPosition)) {
                cardsPositions.remove(i);
                break;
            }
        }
    }

    public ArrayList<Vector2> getAvailablePositions() {
        return availablePositions;
    }

    public ArrayList<Vector2> getCardsPositions() {
        return cardsPositions;
    }
}
