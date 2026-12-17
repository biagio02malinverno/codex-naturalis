package it.polimi.ingsw.lb03.GUI.components.javafx;

import it.polimi.ingsw.lb03.GUI.components.javafx.gameSelectionMenu.playersCountSelection.CancelButton;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class PopUpPanel extends StackPane {
    private final VBox panel;
    private StackPane header;
    private StackPane body;
    private StackPane bottom;
    private final String headerColor;

    public PopUpPanel(float width, float height, String bodyColor, String headerColor) {
        this.headerColor = headerColor;

        panel = new VBox();
        panel.setMaxHeight(height);
        panel.setMaxWidth(width);

        panel.setStyle(
                "-fx-background-radius: 18 18 18 18;" +
                        "-fx-background-color:" + bodyColor + ";" +
                        "-fx-border-radius: 18 18 18 18;"
        );
        getChildren().add(panel);

        ScenesManager.getInstance().getActiveScene().getStackPane().getChildren().add(this);

        build();
    }

    private void build() {
        //creating header
        header = new StackPane();
        header.setStyle("-fx-background-color: " + headerColor + "; -fx-background-radius: 18 18 0 0");
        header.setPadding(new Insets(20));

        //creating body
        body = new StackPane();
        body.setPadding(new Insets(10));
        VBox.setVgrow(body, Priority.ALWAYS);

        //creating bottom
        bottom = new StackPane();
        bottom.setPadding(new Insets(0, 0, 10, 0));

        panel.getChildren().add(header);
        panel.getChildren().add(body);
        panel.getChildren().add(bottom);
    }

    public VBox getPanel() {
        return panel;
    }

    public void close() {
        ScenesManager.getInstance().getActiveScene().getStackPane().getChildren().remove(this);
    }

    public StackPane getHeader() {
        return header;
    }

    public StackPane getBody() {
        return body;
    }

    public StackPane getBottom() {
        return bottom;
    }
}
