import java.util.ArrayList;
import java.util.List;

// UC1 - Initialize Train and Display Consist Summary
public class UC1_TrainConsistApp {

    public static void main(String[] args) {

        // Print welcome message
        System.out.println("=== Train Consist Management App ===");

        // Initialize an empty List using ArrayList (dynamic collection)
        List<String> trainConsist = new ArrayList<>();

        // Display initial bogie count using size()
        System.out.println("Train consist initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        System.out.println("Application started successfully. Ready to manage bogies.");
    }
}
