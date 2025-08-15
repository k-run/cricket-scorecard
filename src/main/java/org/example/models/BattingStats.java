package org.example.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BattingStats {
    private int runs;
    private int ballsFaced;
    private int fours;
    private int sixes;
    private boolean isOut;

}
