package it.polimi.ingsw.lb03.GUI.components.javafx;

import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class ResizingButton extends Button {
    private final float aspectRatio;

    public ResizingButton(float aspectRatio) {
        this.aspectRatio = aspectRatio;
    }


    @Override
    public void resize(double v, double v1) {
        super.resize(v, v1);

        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, getHeight() * 0.45));
        setMaxWidth(aspectRatio * getHeight());
    }
}
