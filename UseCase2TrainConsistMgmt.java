import java.util.ArrayList;
import java.util.List;

/*
 * ==========================================================
 * MAIN CLASS - UseCase2TrainConsistMgmt
 * ==========================================================
 *
 * Use Case 2: Add Passenger Bogies to Train
 */

public class UseCase2TrainConsistMgmt {

    public static void main(String[] args) {

        // ============================================
        // Display Welcome Banner
        // ============================================

        System.out.println("========================================");
        System.out.println("UC2 - Add Passenger Bogies to Train");
        System.out.println("========================================\n");

        // ============================================
        // Create an ArrayList to store passenger bogies
        // ============================================

        List<String> passengerBogies = new ArrayList<>();

        // ============================================
        // CREATE Operation
        // Add passenger bogies
        // ============================================

        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("After Adding Bogies:");
        System.out.println("Passenger Bogies : " + passengerBogies);

        // ============================================
        // DELETE Operation
        // Remove AC Chair
        // ============================================

        passengerBogies.remove("AC Chair");

        System.out.println("\nAfter Removing 'AC Chair':");
        System.out.println("Passenger Bogies : " + passengerBogies);

        // ============================================
        // SEARCH Operation
        // Check if Sleeper exists
        // ============================================

        boolean isAvailable = passengerBogies.contains("Sleeper");

        System.out.println("\nChecking if 'Sleeper' exists:");
        System.out.println("Contains Sleeper? : " + isAvailable);

        // ============================================
        // Display Final Train Consist
        // ============================================

        System.out.println("\nFinal Train Passenger Consist:");
        System.out.println(passengerBogies);

        System.out.println("\nUC2 operations completed successfully...");
    }
}