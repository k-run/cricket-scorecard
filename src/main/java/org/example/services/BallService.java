package org.example.services;

import org.example.Enums.BallType;
import org.example.models.BallOutcome;

public class BallService {
    public BallOutcome parseOutcome(String token) {
        switch (token) {
            case "W":
                return new BallOutcome(BallType.WICKET, 0, true);
            case "Wd":
                return new BallOutcome(BallType.WIDE, 1, false);
            case "Nb":
                return new BallOutcome(BallType.NO_BALL, 1, false);
            default:
                int run = Integer.parseInt(token);
                return new BallOutcome(BallType.NORMAL, run, true);
        }
    }
}
