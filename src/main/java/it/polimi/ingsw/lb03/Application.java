package it.polimi.ingsw.lb03;

import it.polimi.ingsw.lb03.sounds.Audio;
import it.polimi.ingsw.lb03.GUI.gameManagers.ScenesManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;
import it.polimi.ingsw.lb03.GUI.scenes.instances.MainMenu;
import it.polimi.ingsw.lb03.controllers.GUIController;
import it.polimi.ingsw.lb03.controllers.Store;
import it.polimi.ingsw.lb03.utils.Logger;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.awt.*;
import java.net.URL;

public class Application extends javafx.application.Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Codex Naturalis");

        boolean isMac = System.getProperty("os.name").toLowerCase().contains("mac");
        try {
            if (isMac) {
                // For MacOS we have to use AWT to set the icon. this prints a warning but it's the only way
                Platform.runLater(() -> {
                    final Toolkit defaultToolkit = Toolkit.getDefaultToolkit();
                    final URL imageResource = Application.class.getResource("/mac_icon.png");
                    final java.awt.Image image = defaultToolkit.getImage(imageResource);
                    Taskbar.getTaskbar().setIconImage(image);
                });
            } else {
                // For Windows and Linux we can use JavaFX
                Image icon = new Image("/icon.png");
                stage.getIcons().add(icon);
            }
        } catch (Exception e) {
            Logger.log.Error("Could not load app icon: " + e.getMessage());
        }

        // Audio is played only in GUI mode
        Audio audio = new Audio();
        Store.getInstance().setAudio(audio);
        Logger.log.Info("Audio streams created");
        audio.playMusic();
        Logger.log.Info("Music playing");

        stage.setOnCloseRequest(this::closeApplication);

        Store.getInstance().setController(new GUIController());
        TimeManager.getInstance().startGameLoop();

        stage.setMinHeight(100d);
        stage.setMinWidth(200d);
        stage.setWidth(900);
        stage.setHeight(600);

        ScenesManager.getInstance().setStage(stage);
        ScenesManager.getInstance().loadScene(new MainMenu());
    }

    public void closeApplication(Event e) {
        Store.getInstance().getController().closeSocket();
    }
}