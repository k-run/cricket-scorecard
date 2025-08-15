package org.example.models;

import lombok.Getter;

import java.util.UUID;

@Getter
public class EventOnABall {
    private String eventId;
    private int runsScored;
    private boolean isValid;
    private String outcome;

    public EventOnABall(String outcome) {
        this.eventId = UUID.randomUUID().toString();
        this.outcome = outcome;
    }
}
