package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// UC9 - Group Bogies by Type (Collectors.groupingBy)
public class UC9_GroupBogiesByType {

    static class Bogie {
        String name;
        String type;
        int capacity;

        Bogie(String name, String type, int capacity) {
            this.name = name;
            this.type = type;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " [" + type + ", cap=" + capacity + "]";
        }
    }

    // Reusable method: group bogies by their type
    public static Map<String, List<Bogie>> groupByType(List<Bogie> bogies) {
        return bogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));
    }

    public static void main(String[] args) {
        System.out.println("=== UC9: Group Bogies by Type (groupingBy) ===");

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper",     "Passenger", 72));
        bogies.add(new Bogie("AC Chair",    "Passenger", 64));
        bogies.add(new Bogie("Cargo A",     "Goods",      0));
        bogies.add(new Bogie("First Class", "Passenger", 48));
        bogies.add(new Bogie("Cargo B",     "Goods",      0));

        Map<String, List<Bogie>> grouped = groupByType(bogies);

        System.out.println("\nGrouped Bogies:");
        grouped.forEach((type, list) -> {
            System.out.println("\nType: " + type + " (" + list.size() + " bogies)");
            list.forEach(b -> System.out.println("  " + b));
        });
    }
}
