package org.example.services;

import org.example.models.BattingStats;

public class BattingStatsService {
    public void addRuns(BattingStats battingStats, int runs) {
        battingStats.setRuns(battingStats.getRuns() + runs);
        if(runs == 4) {
            battingStats.setFours(battingStats.getFours() + 1);
        }
        if(runs == 6) {
            battingStats.setFours(battingStats.getSixes() + 1);
        }
    }

    public void incrementBallsFaced(BattingStats battingStats) {
        battingStats.setBallsFaced(battingStats.getBallsFaced() + 1);
    }

    public void markOut(BattingStats battingStats){
        battingStats.setOut(true);
    }
}
