package it.polimi.ingsw.lb03.GUI.components.custom.utils;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances.CardGameObject;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.DrawableCardUI;
import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances.SlidingPanelUI;
import it.polimi.ingsw.lb03.GUI.gameManagers.PanelManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.ScreenPercentageTransform;
import it.polimi.ingsw.lb03.GUI.scenes.CustomScene;
import it.polimi.ingsw.lb03.utils.Constants;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class DrawableCardContainer {
    private static final Vector2[] DRAWABLE_CARDS_POSITIONS = {
            new Vector2(.38f, .09f),
            new Vector2(.38f, .23f),
            new Vector2(.38f, .37f),
            new Vector2(.77f, .09f),
            new Vector2(.77f, .23f),
            new Vector2(.77f, .37f)
    };
    private static final Vector2 PANEL_CARD_SIZE = new Vector2(.18f, .06f);

    SlidingPanelUI panel;
    private final DrawableCardUI[] drawableCards = new DrawableCardUI[6];

    public DrawableCardContainer(SlidingPanelUI panel) {
        this.panel = panel;
        PanelManager.getInstance().setDrawableCardContainer(this);
    }


    public void addDrawableCard(CardGameObject card, int position) {
        DrawableCardUI drawableCard = new DrawableCardUI(card, Vector2.zero, Vector2.zero);
        ScenesManager.getInstance().getActiveScene().instantiate(drawableCard);

        addDrawableCard(drawableCard, position);
    }

    public void addDrawableCard(DrawableCardUI card, int position) {
        if (position < 0 || position >= 6)
            throw new RuntimeException("Invalid position");

        if (drawableCards[position] != null) {
            throw new RuntimeException("Can't create a new drawable card because one is already instantiated at this position");
        }

        drawableCards[position] = card;
        updateDrawableCardsPosition();
        updateDrawableCardsSize();
    }

    public void addDrawableCard(List<CardGameObject> cards) {
        for (int i = 0; i < drawableCards.length && i < cards.size(); i++) {
            addDrawableCard(cards.get(i), i);
        }
    }

    public void clearDrawableCards() {
        CustomScene scene = ScenesManager.getInstance().getActiveScene();
        Arrays.stream(drawableCards).filter(Objects::nonNull).forEach(scene::destroy);
        Arrays.fill(drawableCards, null);
    }

    private void updateDrawableCardsPosition() {
        for (int i = 0; i < 6; i++) {
            if (drawableCards[i] == null)
                continue;

            drawableCards[i].getTransform().position = ScreenPercentageTransform
                    .parentRelatedPositionToScreenPosition(
                            DRAWABLE_CARDS_POSITIONS[i],
                            panel.getTransform()
                    );
        }
    }

    private void updateDrawableCardsSize() {
        Arrays.stream(drawableCards).filter(Objects::nonNull).forEach(
                drawableCard ->
                        drawableCard.getTransform().size = ScreenPercentageTransform
                                .parentRelatedSizeToScreenSize(PANEL_CARD_SIZE, panel.getTransform())

        );
    }

    public void update() {
        updateDrawableCardsPosition();
        updateDrawableCardsSize();
    }

    public void prioritizeRendering() {
        CustomScene scene = ScenesManager.getInstance().getActiveScene();
        Arrays.stream(drawableCards).forEach(scene::renderAsLast);
    }


    public int removeDrawableCard(DrawableCardUI card) {
        int pos = Arrays.asList(drawableCards).indexOf(card);
        if (pos != -1)
            drawableCards[pos] = null;
        return pos;
    }

}
