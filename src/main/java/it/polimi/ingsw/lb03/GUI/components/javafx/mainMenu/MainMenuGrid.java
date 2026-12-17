package it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu;

import it.polimi.ingsw.lb03.GUI.components.javafx.MenuGrid;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class MainMenuGrid extends MenuGrid {
    public MainMenuGrid() {
        super();
        setConstraints();
    }

    private void setConstraints() {
        addColumn(20, HPos.LEFT);
        addColumn(60, HPos.CENTER);
        addColumn(20);

        addRow(12, VPos.TOP);
        addRow(39);
        addRow(9, VPos.BOTTOM);
        addRow(2);
        addRow(11, VPos.TOP);
        addRow(27);
    }
}
