package org.example.services;

import org.example.models.BattingStats;
import org.example.models.Player;

public class PlayerService {
    private BattingStatsService battingStatsService;
    private BowlingStatsService bowlingStatsService;

    public PlayerService(BattingStatsService battingStatsService, BowlingStatsService bowlingStatsService) {
        this.battingStatsService = battingStatsService;
        this.bowlingStatsService = bowlingStatsService;
    }

    public void addRuns(Player player, int runs) {
        battingStatsService.addRuns(player.getBattingStats(), runs);
    }

    public void incrementBallsFaced(Player player) {
        battingStatsService.incrementBallsFaced(player.getBattingStats());
    }

    public void markOut(Player player) {
        battingStatsService.markOut(player.getBattingStats());
    }
}
