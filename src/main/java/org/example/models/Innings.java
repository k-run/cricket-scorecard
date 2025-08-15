package org.example.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Innings {
    private Team battingTeam;
    private Team bowlingTeam;
    private int maxOvers;
    private List<Over> overList;
    private Player striker;
    private Player nonStriker;
    @Setter
    private boolean isCompleted;
    private int nextBatterIndex;

    public Innings(Team battingTeam, Team bowlingTeam, int maxOvers) {
        this.battingTeam = battingTeam;
        this.bowlingTeam = bowlingTeam;
        this.maxOvers = maxOvers;
        this.striker = battingTeam.getPlayerList().get(0);
        this.nonStriker = battingTeam.getPlayerList().get(1);
        this.isCompleted = false;
        this.nextBatterIndex = 2;
        this.overList = new ArrayList<>();
    }
}
