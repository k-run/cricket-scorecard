package org.example.services;

import org.example.models.Player;
import org.example.models.Team;

import java.util.Scanner;

public class MatchService {
    private InningsService inningsService;
    private ScoreCardService scoreCardService;

    public MatchService(InningsService inningsService, ScoreCardService scoreCardService) {
        this.inningsService = inningsService;
        this.scoreCardService = scoreCardService;
    }

    private Player pickBowler(Team bowling, int overNum) {
        int idx = overNum % bowling.getPlayerList().size();
        return bowling.getPlayerList().get(idx);
    }

    public void playMatch(Scanner sc, Team team1, Team team2, int maxOvers) {
        InningsService.InningsState s1 = new InningsService.InningsState(team1, team2, maxOvers);

        while (!s1.isCompleted) {
            System.out.println("Over " + (s1.completedOvers + 1) + " : ");
            Player bowler = pickBowler(team2, s1.completedOvers);
            inningsService.playOver(sc, s1, bowler);
            scoreCardService.printBattingScoreCard(
                    team1, s1.striker, s1.nonStriker,
                    s1.completedOvers,
                    s1.ballsInCurrentOver % 6);
        }

        // bowling summary
        scoreCardService.printBowlingScoreCard("Bowling summary: ( " + team2.getTeamName() + " ) " , s1.bowlersUsed);


        InningsService.InningsState s2 = new InningsService.InningsState(team2, team1, maxOvers);

        while (!s2.isCompleted) {
            System.out.println("Over " + (s2.completedOvers + 1) + " : ");
            Player bowler = pickBowler(team1, s2.completedOvers);
            inningsService.playOver(sc, s2, bowler);
            scoreCardService.printBattingScoreCard(
                    team2, s2.striker, s2.nonStriker,
                    s2.completedOvers,
                    s2.ballsInCurrentOver % 6);
        }

        // bowling summary
        scoreCardService.printBowlingScoreCard("Bowling summary: ( " + team1.getTeamName() + " ) " , s2.bowlersUsed);

        if(team2.getTotalRuns() > team1.getTotalRuns()) {
            int wktsInHand = team2.getPlayerList().size() - 1 - team1.getTotalWickets();
            System.out.println("Team " + team2.getTeamName() + " won by " + wktsInHand + " wickets");
        }
        else if(team2.getTotalRuns() < team1.getTotalRuns()) {
            System.out.println("Team " + team1.getTeamName() + " won by " + (team1.getTotalRuns() - team2.getTotalRuns()) + " runs");
        }
        else {
            System.out.println("Match tied");
        }
    }
}
