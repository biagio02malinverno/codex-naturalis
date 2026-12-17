package it.polimi.ingsw.lb03.GUI.components.javafx.errors;

import it.polimi.ingsw.lb03.GUI.components.javafx.PopUpPanel;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.OverrunStyle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ErrorPopUp extends PopUpPanel {
    private String message;

    public ErrorPopUp(String message) {
        super(400, 200, "#a10000", "#520000");

        this.message = message;
        build();
    }

    private void build() {

        //addingBorder
        getPanel().setStyle("-fx-border-color: #410000;" + getPanel().getStyle());

        //creating header text
        getHeader().setPadding(new Insets(10));
        Label headerText = new Label("Error");
        headerText.setStyle("-fx-text-fill: white");
        headerText.setFont(Font.font("Verdana", FontWeight.BOLD, 25));
        getHeader().getChildren().add(headerText);

        //creating body text
        Label bodyText = new Label(message);
        bodyText.textOverrunProperty().set(OverrunStyle.CENTER_ELLIPSIS);
        bodyText.setWrapText(true);
        bodyText.setStyle("-fx-text-alignment: center; -fx-text-fill: white");
        bodyText.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
        getBody().getChildren().add(bodyText);

        //adding close button
        Button closeButton = new CloseErrorButton(this);
        getBottom().getChildren().add(closeButton);

    }
}
