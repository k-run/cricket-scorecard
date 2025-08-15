package org.example.services;

import org.example.models.Player;
import org.example.models.Team;

import java.util.List;

public class ScoreCardService {
    private BowlingStatsService bowlingStatsService;

    public ScoreCardService(BowlingStatsService bowlingStatsService) {
        this.bowlingStatsService = bowlingStatsService;
    }

    public void printBattingScoreCard(Team batting, Player striker, Player nonStriker,
                                      int completedOvers, int ballsInCurrentOver) {
        System.out.println("Scorecard for : " + batting.getTeamName());
        System.out.println("Player Name\tScore\t4s\t6s\tBalls");

        for(Player player : batting.getPlayerList()) {
            String star = (!player.getBattingStats().isOut() && (player == striker || player == nonStriker)) ? "*" : "";

            System.out.println(
                    player.getPlayerName() + star + "\t" +
                    player.getBattingStats().getRuns() + "\t" +
                            player.getBattingStats().getFours() + "\t" +
                            player.getBattingStats().getSixes() + "\t" +
                    player.getBattingStats().getBallsFaced()
            );
        }

        System.out.println("Total: " + batting.getTotalRuns() + "-" + batting.getTotalWickets());
        System.out.println("Extras: " + batting.getExtras());
        System.out.println("Overs: " + completedOvers + "." + ballsInCurrentOver);
        System.out.println();
    }

    public void printBowlingScoreCard(String header, List<Player> bowlers) {
        System.out.println(header);
        System.out.println("Bowlers\tOvers\tRuns\tWickets\tEcon");

        for (Player player : bowlers) {
            int balls = player.getBowlingStats().getBallsBowled();
            String overs = (balls / 6) + "." + (balls % 6);
            double econ = bowlingStatsService.getEconomyRate(player.getBowlingStats());

            System.out.println(
                    player.getPlayerName() + "\t" + overs + "\t" +
                    player.getBowlingStats().getRunsConceded() + "\t" +
                    player.getBowlingStats().getWickets() + "\t" +
                    String.format("%.2f", econ)
            );
        }

        System.out.println();
    }
}
