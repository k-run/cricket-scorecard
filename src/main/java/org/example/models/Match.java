package org.example.models;

import lombok.Getter;

@Getter
public class Match {
    private Team team1;
    private Team team2;
    private int maxOvers;

    public Match(Team team1, Team team2, int maxOvers) {
        this.team1 = team1;
        this.team2 = team2;
        this.maxOvers = maxOvers;
    }
}
