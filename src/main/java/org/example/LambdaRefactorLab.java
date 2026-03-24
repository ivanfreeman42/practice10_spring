package org.example;

import java.util.Comparator;
import java.util.List;

public class LambdaRefactorLab {
    public static void sortAnonymous(List <Event> l){
        l.sort(new Comparator<Event>() {
            @Override
            public int compare(Event o1, Event o2) {
                return o1.getDurationMinutes().compareTo(o2.getDurationMinutes());
            }
        });
    }
   public static void sortLambda(List <Event> l){
        l.sort((e1, e2 )-> e1.getDurationMinutes().compareTo(e2.getDurationMinutes()));
   }
   public static void sortReference(List <Event> l){
        l.sort(Comparator.comparing(Event::getDurationMinutes));
   }
}
