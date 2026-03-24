package org.example;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Main {
   public static void main(String[] args) {
       Event e1 = new Event("event1", ZonedDateTime.of(LocalDateTime.of(2026, 03, 24, 8, 45), ZoneId.of("Europe/Kyiv")), Duration.ofMinutes(80), "Europe/Kyiv", 1);
       Event e2 = new Event("event2", ZonedDateTime.of(LocalDateTime.of(2026, 03, 24, 13, 0), ZoneId.of("Europe/Kyiv")), Duration.ofMinutes(30), "Europe/Kyiv", 2);
       Event e3 = new Event("event3", ZonedDateTime.of(LocalDateTime.of(2026, 03, 24, 14, 30), ZoneId.of("Europe/Kyiv")), Duration.ofMinutes(50), "Europe/Kyiv", 3);
       Event e4 = new Event("event4", ZonedDateTime.of(LocalDateTime.of(2026, 03, 24, 9, 0), ZoneId.of("Europe/Kyiv")), Duration.ofMinutes(20), "Europe/Kyiv", 4);
       List<Event> events = new ArrayList<>();
       events.add(e1);
       events.add(e2);
       events.add(e3);
       events.add(e4);
       for (Event event : events) {
           System.out.println(event.label());
       }
       System.out.println('\n');
       System.out.println(EventLab.pick(events, EventLab.isMorning));

       System.out.println('\n');
       System.out.println(EventLab.labels(events, EventLab.funcLabel));

       System.out.println('\n');
       EventLab.notifyAll(events, EventLab.notifyConsumer);

       System.out.println('\n');
       List<Event> events2 = EventLab.supply(EventLab.supplierDefault);

       System.out.println('\n');
       System.out.println(events2);

       System.out.println('\n');
       System.out.println(EventLab.filterByTwo(events, EventLab.isMorning, EventLab.isShort));

       System.out.println('\n');
       System.out.println(EventLab.findConflicts(events));

       LambdaRefactorLab.sortAnonymous(events);
       System.out.println(events);
   }
}
