package it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu;

import it.polimi.ingsw.lb03.GUI.components.javafx.MenuGrid;
import it.polimi.ingsw.lb03.GUI.scenes.instances.GameSelectionMenu;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.layout.Background;
import javafx.scene.paint.Color;

public class GameSelectionMenuGrid extends MenuGrid {
    public GameSelectionMenuGrid() {
        setConstraints();
    }

    private void setConstraints() {
        addColumn(20);
        addColumn(60, HPos.CENTER);
        addColumn(20);

        addRow(5);
        addRow(10, VPos.CENTER);
        addRow(55);
        addRow(10);
        addRow(10);
        addRow(10);

    }
}
