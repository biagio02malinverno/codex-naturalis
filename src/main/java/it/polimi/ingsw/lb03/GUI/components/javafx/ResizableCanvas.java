package it.polimi.ingsw.lb03.GUI.components.javafx;

import javafx.scene.canvas.Canvas;

/** extension of the basic javafx canvas that makes it a resizable component **/
public class ResizableCanvas extends Canvas {

    public ResizableCanvas(float width, float height){
        super(width, height);
    }

    @Override
    public boolean isResizable() {
        return true;
    }

    @Override
    public double maxHeight(double width) {
        return Double.POSITIVE_INFINITY;
    }

    @Override
    public double maxWidth(double height) {
        return Double.POSITIVE_INFINITY;
    }

    @Override
    public double minWidth(double height) {
        return 1D;
    }

    @Override
    public double minHeight(double width) {
        return 1D;
    }

    @Override
    public void resize(double width, double height) {
        this.setWidth(width);
        this.setHeight(height);
    }
}
