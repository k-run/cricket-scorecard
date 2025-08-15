package org.example.services;

import org.example.models.Player;

public class BowlingService {
    private BowlingStatsService bowlingStatsService;

    public BowlingService(BowlingStatsService bowlingStatsService) {
        this.bowlingStatsService = bowlingStatsService;
    }

    public void addRunsConceded(Player bowler, int runs) {
        bowlingStatsService.addRunsConceded(bowler.getBowlingStats(), runs);
    }

    public void addLegalBall(Player bowler) {
        bowlingStatsService.incrementBallsBowled(bowler.getBowlingStats());
    }

    public void addWicket(Player bowler) {
        bowlingStatsService.addWicket(bowler.getBowlingStats());
    }
}
