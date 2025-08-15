package org.example.models;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Over {
    private String overId;
    private List<BallOutcome> deliveries;

    public Over() {
        this.overId = UUID.randomUUID().toString();
        deliveries = new ArrayList<>();
    }
}
