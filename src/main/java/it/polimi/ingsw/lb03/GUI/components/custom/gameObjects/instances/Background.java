package it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.GameObject;
import it.polimi.ingsw.lb03.GUI.components.custom.gameObjects.camera.Camera;
import it.polimi.ingsw.lb03.GUI.components.custom.utils.ImageLoader;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.maths.Vector2;
import it.polimi.ingsw.lb03.utils.Constants;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Background extends GameObject {
    private final Image backgroundImage;
    private final float tileSize = Constants.CARDS_CENTER_GAP_X * 2;

    public Background(Image backgroundImage) {
        this.backgroundImage = backgroundImage;
    }

    @Override
    public void render(GraphicsContext gc) {
        Camera cam = ScenesManager.getInstance().getActiveCamera();

        float cameraWidth = cam.getViewWidth();
        float screenAR = ScenesManager.getInstance().getSceneWidth() / ScenesManager.getInstance().getSceneHeight();
        Vector2 cameraSize = new Vector2(cameraWidth, cameraWidth * screenAR);
        Vector2 cameraPos = cam.getTransform().getWorldPosition();

        Vector2 startingPos = Vector2.sub(cameraPos, cameraSize);
        Vector2 endingPos = Vector2.add(cameraPos, cameraSize);


        float tiledX = (float) (Math.floor(startingPos.x / tileSize) - 1) * tileSize;
        float tiledStartX = tiledX;
        float tiledY = (float) Math.floor(startingPos.y / tileSize) * tileSize;

        gc.setGlobalAlpha(0.13);


        Vector2 drawSize = cam.worldToScreenSize(new Vector2(tileSize, tileSize));
        while (tiledY < endingPos.y) {
            while (tiledX < endingPos.x) {
                tiledX += tileSize;

                Vector2 drawPos = Vector2.sub(cam.worldToScreenCoords(new Vector2(tiledX, tiledY)), drawSize.div(2));

                gc.drawImage(
                        backgroundImage,
                        drawPos.x,
                        drawPos.y,
                        drawSize.x,
                        drawSize.y
                );
            }
            tiledX = tiledStartX;
            tiledY += tileSize;
        }

        gc.setGlobalAlpha(1);
    }
}
