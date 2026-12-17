package it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.instances;

import it.polimi.ingsw.lb03.GUI.components.custom.gameUIs.GameUI;
import it.polimi.ingsw.lb03.GUI.components.javafx.InfoText;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;

public class InfoTextAnimator extends GameUI {
    InfoText infoText;
    float timeElapsed = 0;
    float size = 0;


    public InfoTextAnimator(String text) {
        infoText = new InfoText(text);

        TimeManager.getInstance().doLater(() -> TimeManager.getInstance().addUpdater(this));
    }

    @Override
    public void update() {
        timeElapsed += TimeManager.getInstance().getDeltaTime();

        if (timeElapsed < 1) {
            size += TimeManager.getInstance().getDeltaTime() * 80;
            infoText.setFontSize(size);
        } else if (timeElapsed > 2) {
            infoText.close();
            TimeManager.getInstance().doLater(() -> TimeManager.getInstance().removeUpdater(this));
        } else {
            infoText.setOpacity(infoText.getOpacity() - TimeManager.getInstance().getDeltaTime());
        }
    }
}
