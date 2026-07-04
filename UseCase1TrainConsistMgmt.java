import java.util.ArrayList;
import java.util.List;

/*
 * ==========================================================
 * MAIN CLASS - UseCase1TrainConsistMgmt
 * ==========================================================
 *
 * Use Case 1: Initialize Train and Display Consist Summary
 */

public class UseCase1TrainConsistMgmt {

    public static void main(String[] args) {

        // ============================================
        // Display Welcome Banner
        // ============================================

        System.out.println("========================================");
        System.out.println("=== Train Consist Management App ===");
        System.out.println("========================================\n");

        // ============================================
        // Create an empty dynamic list
        // to store train bogies.
        // ============================================

        List<String> trainConsist = new ArrayList<>();

        // ============================================
        // Display initial train information
        // ============================================

        System.out.println("Train initialized successfully...");

        // Display number of bogies
        System.out.println("Initial Bogie Count : " + trainConsist.size());

        // Display current train consist
        System.out.println("Current Train Consist : " + trainConsist);

        System.out.println();

        System.out.println("System ready for operations...");
    }
}