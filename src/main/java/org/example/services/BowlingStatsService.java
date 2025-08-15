package org.example.services;

import org.example.models.BowlingStats;

public class BowlingStatsService {
    public void addRunsConceded(BowlingStats bowlingStats, int runs) {
        bowlingStats.setRunsConceded(bowlingStats.getRunsConceded() + runs);
    }

    public void incrementBallsBowled(BowlingStats bowlingStats) {
        bowlingStats.setBallsBowled(bowlingStats.getBallsBowled() + 1);
    }

    public void addWicket(BowlingStats bowlingStats) {
        bowlingStats.setWickets(bowlingStats.getWickets() + 1);
    }

    public double getEconomyRate(BowlingStats bowlingStats) {
        int ballsBowled = bowlingStats.getBallsBowled();
        int runsConceded = bowlingStats.getRunsConceded();

        return ballsBowled == 0 ? 0.0 : (runsConceded / (ballsBowled/ 6.0));
    }
}
