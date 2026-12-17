package it.polimi.ingsw.lb03.GUI.gameManagers;

import it.polimi.ingsw.lb03.GUI.components.custom.GameEntity;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.function.Consumer;


/**
 * class for managing game loop and update methods
 **/
public final class TimeManager {
    private static TimeManager instance;

    /**
     * desired frames per second
     **/
    public final float targetFPS = 60f;

    /**
     * time in nanoseconds since last update
     **/
    private long lastNanoTime;

    /**
     * time passed between last update and this update
     **/
    private float deltaTime;

    /**
     * game entities that need to be updated should appear in this list
     **/
    private final List<GameEntity> updaters = new ArrayList<>();

    /**
     * true if game loop is running
     **/
    private boolean isRunning = true;

    private final Queue<Runnable> thingsToDo = new ArrayDeque<>();

    public static TimeManager getInstance() {
        if (instance == null)
            instance = new TimeManager();
        return instance;
    }


    /**
     * starts the game loop, should be called before initializing the scene
     **/
    public void startGameLoop() {
        Timeline gameLoop = new Timeline(new KeyFrame(Duration.millis(1000f / targetFPS), e -> update()));
        gameLoop.setCycleCount(Animation.INDEFINITE);
        gameLoop.play();
    }

    public void stopGameLoop() {
        isRunning = false;
    }

    public void resumeGameLoop() {
        isRunning = true;
    }

    private void computeDeltaTime() {
        long time = System.nanoTime();
        deltaTime = (time - lastNanoTime) / (float) Math.pow(10, 9);
        if (lastNanoTime == 0)
            deltaTime = 0;
        lastNanoTime = time;
    }

    /**
     * update is called once per frame while running.
     * it's used to update inputs, game entities and the scene
     **/
    private synchronized void update() {
        if (!isRunning)
            return;

        // calculate delta time
        computeDeltaTime();

        InputManager.getInstance().updateMousePosition();

        if (deltaTime < 10f)
            notifyUpdaters();


        while (!thingsToDo.isEmpty())
            thingsToDo.poll().run();

        // render the scene
        ScenesManager.getInstance().getActiveScene().render();
    }

    public float getDeltaTime() {
        return deltaTime;
    }

    /**
     * adds a game entity to the updaters list
     *
     * @param updater game entity that need to be updated
     **/
    public void addUpdater(GameEntity updater) {
        updaters.add(updater);
    }

    /**
     * removes a game entity to the updaters list
     *
     * @param updater game entity that no longer needs to be updated
     **/
    public void removeUpdater(GameEntity updater) {
        updaters.remove(updater);
    }


    public void doLater(Runnable runnable) {
        thingsToDo.add(runnable);
    }


    /**
     * once per frame calls the update method for each updater stored
     **/
    private void notifyUpdaters() {
        updaters.forEach(GameEntity::update);
    }

    /**
     * clears updater list
     **/
    public void clearUpdaters() {
        updaters.clear();
    }


}
