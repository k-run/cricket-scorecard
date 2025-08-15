package org.example.services;

import org.example.models.Player;
import org.example.models.Team;

public class TeamService {
    public void addPlayer(Team team, Player player) {
        team.getPlayerList().add(player);
    }

    public void addRuns(Team team, int runs) {
        team.setTotalRuns(team.getTotalRuns() + runs);
    }

    public void addExtras(Team team, int extras) {
        team.setExtras(team.getExtras() + extras);
        addRuns(team, extras);
    }

    public void addWicket(Team team, int wickets) {
        team.setTotalWickets(team.getTotalWickets() + wickets);
    }
}
