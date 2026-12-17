package it.polimi.ingsw.lb03.GUI.components.javafx.mainMenu;

import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class UsernameField extends TextField {

    public UsernameField() {
        super();

        styleField();
    }

    @Override
    public void resize(double v, double v1) {
        super.resize(v, v1);


        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, .45 * getHeight()));
        setMaxWidth(5 * getHeight());
    }


    private void styleField() {
        setPromptText("Insert username");
        setPrefHeight(60);
        setAlignment(Pos.CENTER);
        setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.REGULAR, 30f));
    }

}
