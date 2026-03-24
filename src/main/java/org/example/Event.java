package org.example;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Event {
    private String title;
    private ZonedDateTime start;
    private Duration durationMinutes;
    private String zone;
    private int track;
    public Event(String title, ZonedDateTime start, Duration durationMinutes, String zone, int track) {
        this.title = title;
        this.start = start;
        this.durationMinutes = durationMinutes;
        this.zone = zone;
        this.track = track;
    }
    public Event() {
        this.title = "";
        this.start = ZonedDateTime.now();
        this.durationMinutes = Duration.ZERO;
        this.zone = "";
        this.track = 0;
    }
    public ZonedDateTime end(){
        return start.plus(durationMinutes);
    }
    public String label(){
        return title + " " + track;
    }

    public String getTitle() {
        return title;
    }
    public ZonedDateTime getStart() {
        return start;
    }
    public Duration getDurationMinutes() {
        return durationMinutes;
    }
    public String getZone() {
        return zone;
    }
    public int getTrack() {
        return track;
    }
    public void setStart(ZonedDateTime start) {
        this.start = start;
    }
    @Override
    public String toString() {
        return label() + ", starting at: " + start + ", duration: " + durationMinutes.toMinutes();
    }
}
