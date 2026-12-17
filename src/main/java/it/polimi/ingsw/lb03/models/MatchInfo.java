package it.polimi.ingsw.lb03.models;

import java.io.Serializable;
import java.util.Arrays;

/**
 * This class represents the information of a match
 * Used to show the list of matches
 */
public final class MatchInfo implements Serializable {
    private final String name;
    private final Player[] players;
    private final int maxPlayers;
    private final int port;

    public MatchInfo(String name, Player[] players, int maxPlayers, int port) {
        this.name = name;
        this.players = players;
        this.maxPlayers = maxPlayers;
        this.port = port;
    }

    public String getName() {
        return name;
    }

    public Player[] getPlayers() {
        return players;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public int getPort() {
        return port;
    }

    @Override
    public String toString() {
        return "MatchInfo{" +
                "name='" + name + '\'' +
                ", players=" + Arrays.toString(players) +
                ", maxPlayers=" + maxPlayers +
                ", port='" + port + '\'' +
                '}';
    }
}
