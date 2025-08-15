package org.example.models;

import org.example.Enums.BallType;
import lombok.Getter;

@Getter
public class BallOutcome {
    private final BallType ballType;
    private final int runs;
    private final boolean isLegal;

    public BallOutcome(BallType ballType, int runs, boolean isLegal) {
        this.ballType = ballType;
        this.runs = runs;
        this.isLegal = isLegal;
    }

}
