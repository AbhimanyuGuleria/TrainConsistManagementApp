package main;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// UC8 - Filter Passenger Bogies Using Streams
public class UC8_FilterBogiesStream {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " (capacity=" + capacity + ")";
        }
    }

    // Reusable method: filter bogies by minimum capacity
    public static List<Bogie> filterByCapacity(List<Bogie> bogies, int minCapacity) {
        return bogies.stream()
                .filter(b -> b.capacity > minCapacity)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println("=== UC8: Filter Passenger Bogies Using Streams ===");

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 64));
        bogies.add(new Bogie("First Class", 48));
        bogies.add(new Bogie("Economy", 90));

        System.out.println("All bogies: " + bogies);

        List<Bogie> filtered = filterByCapacity(bogies, 60);

        System.out.println("\nBogies with capacity > 60:");
        filtered.forEach(System.out::println);
        System.out.println("Total matching bogies: " + filtered.size());
    }
}

