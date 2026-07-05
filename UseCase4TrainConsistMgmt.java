import java.util.LinkedList;
import java.util.List;

/*
 * ==========================================================
 * MAIN CLASS - UseCase4TrainConsistMgmt
 * ==========================================================
 *
 * Use Case 4: Maintain Ordered Bogie Consist
 *
 * Description:
 * This class models the physical chaining of train bogies
 * using LinkedList for ordered operations.
 */

public class UseCase4TrainConsistMgmt {

    public static void main(String[] args) {

        // ============================================
        // Display Welcome Banner
        // ============================================

        System.out.println("========================================");
        System.out.println("UC4 - Maintain Ordered Bogie Consist");
        System.out.println("========================================\n");

        // ============================================
        // Create a LinkedList
        // ============================================

        List<String> trainConsist = new LinkedList<>();

        // ============================================
        // Add bogies in sequence
        // ============================================

        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Initial Train Consist:");
        System.out.println(trainConsist);

        // ============================================
        // Insert Pantry Car at index 2
        // ============================================

        trainConsist.add(2, "Pantry Car");

        System.out.println("\nAfter Inserting 'Pantry Car' at position 2:");
        System.out.println(trainConsist);

        // ============================================
        // Remove first and last bogies
        // ============================================

        LinkedList<String> list = (LinkedList<String>) trainConsist;
        list.removeFirst();
        list.removeLast();

        System.out.println("\nAfter Removing First and Last Bogie:");
        System.out.println(list);

        System.out.println("\nUC4 ordered consist operations completed...");
    }
}