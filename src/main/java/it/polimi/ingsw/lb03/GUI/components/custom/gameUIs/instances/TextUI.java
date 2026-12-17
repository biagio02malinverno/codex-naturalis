package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.GUI.maths.transforms.Transform;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.FixedRatioPercentageTransform;
import it.polimi.ingsw.lb03.GUI.maths.transforms.instances.ScreenPercentageTransform;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class TextUI extends GameUI {
    private String fontType = "Verdana";
    private FontWeight fontWeight = FontWeight.NORMAL;
    private Color fontColor = Color.WHITE;
    String text;

    public TextUI(String text, Vector2 position, Vector2 size, Transform parentTransform) {
        super(new ScreenPercentageTransform(
                position,
                size,
                parentTransform
        ));
        this.text = text;
    }

    public void setFontType(String fontType) {
        this.fontType = fontType;
    }

    public void setFontWeight(FontWeight fontWeight) {
        this.fontWeight = fontWeight;
    }

    public void setFontColor(Color fontColor) {
        this.fontColor = fontColor;
    }

    @Override
    public void render(GraphicsContext gc) {
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        gc.setFill(fontColor);


        Vector2 screenPosition = getTransform().getScreenPosition();
        Vector2 screenSize = getTransform().getScreenSize();
        float height = Math.min(screenSize.x, screenSize.y);

        gc.setFill(Color.BLACK);

        gc.setFont(Font.font(fontType, fontWeight, FontPosture.REGULAR, height * 2));

        gc.fillText(text, screenPosition.x, screenPosition.y);
    }

    public void setInt(int i) {
        if (i < 0 || i > 99)
            throw new RuntimeException("invalid value");

        StringBuilder s = new StringBuilder();

        if (i < 10)
            s.append(0);

        s.append(i);
        text = s.toString();
    }
}
