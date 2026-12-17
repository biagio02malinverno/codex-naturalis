package it.polimi.ingsw.lb03.GUI.components.javafx.gameScene;

import it.polimi.ingsw.lb03.GUI.components.javafx.PopUpPanel;
import it.polimi.ingsw.lb03.GUI.gameManagers.PanelManager;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.cards.objective.ObjectiveCard;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ObjectiveSelectionPopUp extends PopUpPanel {
    public ObjectiveSelectionPopUp(ObjectiveCard obj1, ObjectiveCard obj2) {
        super(600, 400, "#1c1b1b", "#564f4f");

        build(obj1, obj2);
    }

    private void build(ObjectiveCard obj1, ObjectiveCard obj2) {
        Image[] images = loadImages(obj1, obj2);

        getHeader().setPadding(new Insets(10));
        Label headerText = new Label("Select an objective card");
        headerText.setStyle("-fx-text-fill: white");
        headerText.setFont(Font.font("Verdana", FontWeight.BOLD, 25));
        getHeader().getChildren().add(headerText);

        HBox hbox = new HBox();
        hbox.setSpacing(20);
        hbox.setAlignment(Pos.CENTER);

        ImageView objImage1 = new ImageView(images[0]);

        objImage1.setFitWidth(250);
        objImage1.setFitHeight(250 * images[0].getHeight() / images[0].getWidth());

        objImage1.setOnMouseClicked(e -> onClick(obj1, images[0]));

        ImageView objImage2 = new ImageView(images[1]);

        objImage2.setFitWidth(250);
        objImage2.setFitHeight(250 * images[1].getHeight() / images[1].getWidth());
        objImage2.setOnMouseClicked(e -> onClick(obj2, images[1]));

        hbox.getChildren().addAll(objImage1, objImage2);
        getBody().getChildren().add(hbox);
    }

    private void onClick(ObjectiveCard selectedCard, Image sprite) {
        Store.getInstance().getAudio().playButtonPressedSound();
        PanelManager.getInstance().addSecretObjectiveCard(sprite);
        Store.getInstance().getController().chooseSecretObjective(selectedCard);
        close();
    }

    private Image[] loadImages(ObjectiveCard card1, ObjectiveCard card2) {
        Image[] images = new Image[2];
        images[0] = new Image(card1.getFrontImagePath());
        images[1] = new Image(card2.getFrontImagePath());
        return images;
    }

}
