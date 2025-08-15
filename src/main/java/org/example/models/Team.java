package org.example.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Team {
    private String teamId;
    private String teamName;
    private List<Player> playerList;
    @Setter
    private int totalRuns;
    @Setter
    private int totalWickets;
    @Setter
    private int extras;

    public Team(String teamName) {
        this.teamName = teamName;
        this.playerList = new ArrayList<>();
    }
}
