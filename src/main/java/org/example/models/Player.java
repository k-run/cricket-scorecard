package org.example.models;

import lombok.Getter;

import java.util.UUID;

@Getter
public class Player {
    private String playerId;
    private String playerName;
    private Team team;
    private BattingStats battingStats;
    private BowlingStats bowlingStats;

    public Player(String playerName, Team team) {
        this.playerName = playerName;
        this.team = team;
        this.bowlingStats = new BowlingStats();
        this.battingStats = new BattingStats();
        this.playerId = UUID.randomUUID().toString();
    }

}
