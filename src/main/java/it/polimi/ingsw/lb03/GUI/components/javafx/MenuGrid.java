package it.polimi.ingsw.lb03.GUI.components.javafx;

import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class MenuGrid extends GridPane {
    public MenuGrid() {
        super();
    }

    public void addRow(float p) {
        addRow(p, VPos.CENTER);
    }

    public void addRow(float p, VPos VAlignment) {
        RowConstraints r = new RowConstraints();
        r.setPercentHeight(p);
        r.setValignment(VAlignment);
        getRowConstraints().add(r);
    }

    public void addColumn(float p) {
        addColumn(p, HPos.CENTER);
    }

    public void addColumn(float p, HPos HAlignment) {
        ColumnConstraints c = new ColumnConstraints();
        c.setPercentWidth(p);
        c.setHalignment(HAlignment);
        getColumnConstraints().add(c);
    }
}
