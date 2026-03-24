package org.example;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;


public class DateTimeLab {
    public static Instant toInstant(Event e) {
        return e.getStart().toInstant();
    }

}
