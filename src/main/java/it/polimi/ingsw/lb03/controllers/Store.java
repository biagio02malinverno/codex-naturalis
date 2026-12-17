package it.polimi.ingsw.lb03.controllers;

import it.polimi.ingsw.lb03.CLI.CLI;
import it.polimi.ingsw.lb03.network.client.SocketClient;
import it.polimi.ingsw.lb03.sounds.Audio;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private Controller controller;
    private SocketClient gameClient;
    private GameState gameState = GameState.WAITING;
    private String username;
    private List<String> otherPlayers = new ArrayList<>();
    private String serverUrl;
    private CLI cli;

    private static Store instance;

    public static Store getInstance() {
        if (instance == null)
            instance = new Store();
        return instance;
    }

    private Audio audio;

    private boolean isGoofy = false;

    public boolean isGoofy() {
        return isGoofy;
    }

    public void setGoofy(boolean isGoofy) {
        instance.isGoofy = isGoofy;
    }


    public void setAudio(Audio audio) {
        instance.audio = audio;
    }

    public Audio getAudio() {
        return audio;
    }

    public void setGameState(GameState state) {
        instance.gameState = state;
    }

    public GameState getGameState() {
        return instance.gameState;
    }

    public void setGameClient(SocketClient gameClient) {
        instance.gameClient = gameClient;
    }

    public SocketClient getGameClient() {
        return instance.gameClient;
    }

    public void setUsername(String username) {
        instance.username = username;
    }

    public String getUsername() {
        return instance.username;
    }

    public Controller getController() {
        return instance.controller;
    }

    public void setController(Controller controller) {
        instance.controller = controller;
    }

    public void setServerUrl(String url) {
        instance.serverUrl = url;
    }

    public String getServerUrl() {
        return instance.serverUrl;
    }

    public void updateOtherPlayers(List<String> usernames) {
        instance.otherPlayers.clear();
        usernames.stream().filter(u -> !u.equals(instance.username)).forEach(instance.otherPlayers::add);
    }

    public List<String> getOtherPlayers() {
        return instance.otherPlayers;
    }

    public void setCli(CLI cli) {
        instance.cli = cli;
    }

    public CLI getCli() {
        return instance.cli;
    }
}
