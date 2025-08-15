package org.example.services;

import org.example.Enums.BallType;
import org.example.models.BallOutcome;
import org.example.models.Over;
import org.example.models.Player;
import org.example.models.Team;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InningsService {
    private BallService ballService;
    private TeamService teamService;
    private BowlingService bowlingService;
    private PlayerService playerService;

    public InningsService(BallService ballService, TeamService teamService, BowlingService bowlingService, PlayerService playerService) {
        this.ballService = ballService;
        this.teamService = teamService;
        this.bowlingService = bowlingService;
        this.playerService = playerService;
    }

    public static class InningsState {
        public Team batting;
        public Team bowling;
        public int maxOvers;

        public Player striker;
        public Player nonStriker;
        public int nextPlayerIndex;

        public int completedOvers;
        public int ballsInCurrentOver;

        public List<Player> bowlersUsed;
        public boolean isCompleted;

        public InningsState(Team batting, Team bowling, int maxOvers) {
            this.batting = batting;
            this.bowling = bowling;
            this.maxOvers = maxOvers;
            this.striker = batting.getPlayerList().get(0);
            this.nonStriker = batting.getPlayerList().get(1);
            this.bowlersUsed = new ArrayList<>();
            this.completedOvers = 0;
            this.ballsInCurrentOver = 0;
            this.nextPlayerIndex = 2;
        }
    }

    public void playOver(Scanner sc, InningsState s, Player bowler) {
        Over over = new Over();
        s.ballsInCurrentOver = 0;
        if(!s.bowlersUsed.contains(bowler)) {
            s.bowlersUsed.add(bowler);
        }

        while (s.ballsInCurrentOver < 6) {
            String token = sc.next();
            BallOutcome ballOutcome = ballService.parseOutcome(token);
            over.getDeliveries().add(ballOutcome);

            bowlingService.addRunsConceded(bowler, ballOutcome.getRuns());

            if(!ballOutcome.isLegal()) {
                teamService.addExtras(s.batting, ballOutcome.getRuns());
                continue;
            }

            s.ballsInCurrentOver++;
            bowlingService.addLegalBall(bowler);

            if(ballOutcome.getBallType() == BallType.WICKET) {
                playerService.incrementBallsFaced(s.striker);
                playerService.markOut(s.striker);
                teamService.addWicket(s.batting, 1);
                bowlingService.addWicket(bowler);

                // All out ends the innings, only one batter left
                if(s.batting.getTotalWickets() == s.batting.getPlayerList().size() - 1) {
                    s.isCompleted = true;
                    break;
                }

                s.striker = s.batting.getPlayerList().get(s.nextPlayerIndex++);
            }

            else {
                // Normal runs off the bat
                playerService.incrementBallsFaced(s.striker);
                int runs = ballOutcome.getRuns();
                playerService.addRuns(s.striker, runs);
                teamService.addRuns(s.batting, runs);

                // swap strike on odd number of runs
                if((runs & 1) == 1) {
                   swapStrike(s);
                }
            }

            if(s.ballsInCurrentOver == 6) {
                s.completedOvers++;
                swapStrike(s);
            }

            if(s.completedOvers == s.maxOvers) {
                s.isCompleted = true;
            }
        }
    }

    public void swapStrike(InningsState s){
        Player tmp = s.striker;
        s.striker = s.nonStriker;
        s.nonStriker = tmp;
    }
}
