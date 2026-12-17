package it.polimi.ingsw.lb03.GUI.components.javafx.gameScene;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CardGameObject;
import it.polimi.ingsw.lb03.GUI.components.javafx.PopUpPanel;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import it.polimi.ingsw.lb03.models.cards.playable.StarterCard;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class StarterCardSelectionPopUp extends PopUpPanel {
    public StarterCardSelectionPopUp(StarterCard starter) {
        super(600, 400, "#1c1b1b", "#564f4f");

        build(starter);
    }

    private void build(StarterCard starter) {
        Image[] images = loadImages(starter);

        getHeader().setPadding(new Insets(10));
        Label headerText = new Label("Select a starter card face");
        headerText.setStyle("-fx-text-fill: white");
        headerText.setFont(Font.font("Verdana", FontWeight.BOLD, 25));
        getHeader().getChildren().add(headerText);

        HBox hbox = new HBox();
        hbox.setSpacing(20);
        hbox.setAlignment(Pos.CENTER);

        ImageView objImage1 = new ImageView(images[0]);

        objImage1.setFitWidth(250);
        objImage1.setFitHeight(250 * images[0].getHeight() / images[0].getWidth());

        objImage1.setOnMouseClicked(e -> onClick(starter, starter.getFrontside()));

        ImageView objImage2 = new ImageView(images[1]);

        objImage2.setFitWidth(250);
        objImage2.setFitHeight(250 * images[1].getHeight() / images[1].getWidth());
        objImage2.setOnMouseClicked(e -> onClick(starter, starter.getBackside()));

        hbox.getChildren().addAll(objImage1, objImage2);
        getBody().getChildren().add(hbox);
    }

    private void onClick(StarterCard starter, PlayableCardFace selectedFace) {
        Store.getInstance().getAudio().playButtonPressedSound();
        starter.setActiveFace(selectedFace);
        ScenesManager.getInstance().getActiveScene().instantiate(new CardGameObject(starter));

        Store.getInstance().getController().sendPlacedCardMessage(selectedFace, Vector2.zero);
        close();
    }

    private Image[] loadImages(StarterCard card) {
        Image[] images = new Image[2];
        images[0] = new Image(card.getFrontImagePath());
        images[1] = new Image(card.getBackImagePath());
        return images;
    }
}

