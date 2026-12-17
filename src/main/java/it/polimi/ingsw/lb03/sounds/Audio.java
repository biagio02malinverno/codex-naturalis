package it.polimi.ingsw.lb03.sounds;

import it.polimi.ingsw.lb03.utils.Logger;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class Audio {
    private boolean enabled = true;

    MediaPlayer musicClip;
    MediaPlayer cardPlacedClip;
    MediaPlayer cardDealtClip;
    MediaPlayer buttonPressedClip;
    MediaPlayer victoryClip;
    MediaPlayer animalClip;
    MediaPlayer plantClip;

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;

        if (enabled)
            playMusic();
        else
            stopMusic();
    }

    public Audio() {
        try {
            // Music
            Media sound = new Media(getClass().getResource("/medieval-tavern-3.wav").toExternalForm());
            musicClip = new MediaPlayer(sound);
            musicClip.volumeProperty().set(0.3);

            // Sound FXs
            Media cardPlacedFile = new Media(getClass().getResource("/item collect magic 2.wav").toExternalForm());
            cardPlacedClip = new MediaPlayer(cardPlacedFile);
            cardPlacedClip.setOnEndOfMedia(cardPlacedClip::stop);

            Media cardDealtFile = new Media(getClass().getResource("/card deal single 2.wav").toExternalForm());
            cardDealtClip = new MediaPlayer(cardDealtFile);
            cardDealtClip.setOnEndOfMedia(cardDealtClip::stop);

            Media buttonPressedFile = new Media(getClass().getResource("/button light metallic 2.wav").toExternalForm());
            buttonPressedClip = new MediaPlayer(buttonPressedFile);
            buttonPressedClip.setOnEndOfMedia(buttonPressedClip::stop);

            Media victoryFile = new Media(getClass().getResource("/fairy dust accent 2.wav").toExternalForm());
            victoryClip = new MediaPlayer(victoryFile);
            victoryClip.setOnEndOfMedia(victoryClip::stop);

            // Card placements
            Media animalFile = new Media(getClass().getResource("/animal-card-placement.wav").toExternalForm());
            animalClip = new MediaPlayer(animalFile);
            animalClip.setOnEndOfMedia(animalClip::stop);

            Media plantFile = new Media(getClass().getResource("/plant-card-placement.wav").toExternalForm());
            plantClip = new MediaPlayer(plantFile);
            plantClip.setOnEndOfMedia(plantClip::stop);


        } catch (Exception e) {
            Logger.log.Error(e.getMessage());
        }
    }

    public void playMusic() {
        this.musicClip.play();
        this.musicClip.autoPlayProperty().set(true);
    }

    public void stopMusic() {
        this.musicClip.stop();
    }

    // Sound FX do not need a stop method, as they stop automatically, while music keeps on playing

    public void playItemCollectedSound() {
        if (!enabled)
            return;
        this.cardPlacedClip.play();
    }

    public void playCardDealtSound() {
        if (!enabled)
            return;
        this.cardDealtClip.play();
    }

    public void playButtonPressedSound() {
        if (!enabled)
            return;
        this.buttonPressedClip.play();
    }

    public void playAnimalSound() {
        if (!enabled)
            return;
        this.animalClip.play();
    }

    public void playPlantSound() {
        if (!enabled)
            return;
        this.plantClip.play();
    }

    public void playVictorySound() {
        if (!enabled)
            return;
        this.victoryClip.play();
    }
}

