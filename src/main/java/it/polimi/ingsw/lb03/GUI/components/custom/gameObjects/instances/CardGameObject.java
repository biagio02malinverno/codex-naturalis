package it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.GameObject;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCard;
import it.polimi.ingsw.lb03.models.cards.playable.PlayableCardFace;
import javafx.scene.image.Image;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CardGameObject extends GameObject {
    PlayableCard card;

    public CardGameObject(PlayableCard card) {
        this.card = card;

        Image sprite = ImageLoader.load(card.getActiveFace().getImagePath());

        setSprite(sprite);
        float aspectRatio = (float) sprite.getWidth() / (float) sprite.getHeight();

        getTransform().size = new Vector2(2 * aspectRatio, 2);
    }

    public void flip() {
        card.flip();
        setSprite(ImageLoader.load(card.getActiveFace().getImagePath()));
    }

    public PlayableCard getCard() {
        return card;
    }
}
