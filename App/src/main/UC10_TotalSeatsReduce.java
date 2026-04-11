package main;

import java.util.ArrayList;
import java.util.List;

// UC10 - Count Total Seats in Train (Stream reduce)
public class UC10_TotalSeatsReduce {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }

    // Reusable method: sum all bogie capacities using reduce
    public static int totalSeats(List<Bogie> bogies) {
        return bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);
    }

    public static void main(String[] args) {
        System.out.println("=== UC10: Count Total Seats Using Stream reduce() ===");

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper",     72));
        bogies.add(new Bogie("AC Chair",    64));
        bogies.add(new Bogie("First Class", 48));
        bogies.add(new Bogie("Economy",     90));

        System.out.println("Individual capacities:");
        bogies.forEach(b -> System.out.println("  " + b.name + ": " + b.capacity + " seats"));

        int total = totalSeats(bogies);
        System.out.println("\nTotal seating capacity of train: " + total + " seats");
    }
}

