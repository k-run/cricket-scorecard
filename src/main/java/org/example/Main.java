package org.example;

import org.example.models.Player;
import org.example.models.Team;
import org.example.services.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TeamService teamService = new TeamService();
        System.out.println("No of players for each team: ");

        int num = sc.nextInt();
        System.out.println("No of overs: ");
        int overs = sc.nextInt();
        sc.nextLine();

        Team t1 = new Team("India");
        System.out.println("Batting order for " + t1.getTeamName());
        for (int i = 0; i < num; i++) {
            String name = sc.nextLine().trim();
            teamService.addPlayer(t1, new Player(name, t1));
        }

        Team t2 = new Team("Australia");
        System.out.println("Batting order for " + t2.getTeamName());
        for (int i = 0; i < num; i++) {
            String name = sc.nextLine().trim();
            teamService.addPlayer(t2, new Player(name, t2));
        }
        BallService ballService = new BallService();
        BattingStatsService battingStatsService = new BattingStatsService();
        BowlingStatsService bowlingStatsService = new BowlingStatsService();
        BowlingService bowlingService = new BowlingService(bowlingStatsService);

        PlayerService playerService = new PlayerService(battingStatsService, bowlingStatsService);

        InningsService inningsService = new InningsService(ballService, teamService, bowlingService,
                playerService);
        ScoreCardService scoreCardService = new ScoreCardService(bowlingStatsService);

        new MatchService(inningsService, scoreCardService).playMatch(sc, t1, t2, overs);
    }
}