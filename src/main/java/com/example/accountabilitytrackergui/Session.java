package com.example.accountabilitytrackergui;
public class Session {
    private String shortDescription;
    private String longDescription;
    private long startTime;
    private long duration;
    private boolean isActive;

//  Constructor

    public Session() {
        shortDescription = "";
        startTime = System.currentTimeMillis();
        duration = 0;
        isActive = true;
    }
//  Second constructor for parsing

    public Session(String shortDescription, String longDescription, long duration) {
        this.duration = duration;
        this.shortDescription = shortDescription;
        this.longDescription = longDescription;
        duration = 0;
        isActive = true;
    }
    // Creating stopSession method

    public void stopSession(String description, String longDescription) {
        this.shortDescription = description;
        this.longDescription = longDescription;
        long endTime = System.currentTimeMillis();
        duration = (endTime - startTime) / 1000;
        isActive = false;
    }

//  Creating getters for all fields.

    public String getShortDescription() {
        return shortDescription;
    }

    public String getLongDescription() {
        return longDescription;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getDuration() {
        return duration;
    }

    public boolean isActive() {
        return isActive;
    }
}
