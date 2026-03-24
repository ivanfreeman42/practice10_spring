package org.example;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class EventLab {
    public static List<Event> pick(List<Event> l, Predicate<Event> p) {
        return l.stream().filter(p).toList();
    }

    static Predicate<Event> isMorning = e -> e.getStart().toOffsetDateTime().getHour() < 12;

    public static List<String> labels(List<Event> l, Function<Event, String> f) {
        List<String> result = new ArrayList<>();
        for (Event e : l) {
            result.add(f.apply(e));
        }
        return result;
    }

    static Function<Event, String> funcLabel = Event::label;

    public static void notifyAll(List<Event> l, Consumer<Event> c) {
        for (Event e : l) {
            c.accept(e);
        }
    }

    static Consumer<Event> notifyConsumer = System.out::println;

    public static List<Event> supply(Supplier<Event> e) {
       List<Event> result = new ArrayList<>();
       for(int i = 0; i < 5; i++){
           result.add(e.get());
        }
       return result;
    }

    static Supplier<Event> supplierDefault = () -> new Event();
    static Predicate<Event> isShort = event -> event.getDurationMinutes().toMinutes() < 30;

    public static List<Event> filterByTwo(List<Event> l, Predicate<Event> p1, Predicate<Event> p2) {
        return l.stream().filter(p1.and(p2)).toList();
    }

    public static List<Event> findConflicts(List<Event> l) {
        List<Event> result = new ArrayList<>();
        for (Event e1 : l) {
            for (Event e2 : l) {
                if(e1.getStart().toOffsetDateTime().isAfter(e2.getStart().toOffsetDateTime())&&
                e1.getStart().toOffsetDateTime().isBefore(e2.end().toOffsetDateTime())){
                    result.add(e1);
                    result.add(e2);
                }
            }
        }
        return result;
    }

}