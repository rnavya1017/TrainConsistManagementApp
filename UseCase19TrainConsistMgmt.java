import java.util.Arrays;

/**
 * ==============================================================
 * MAIN CLASS - UseCase19TrainConsistMgmt
 * ==============================================================
 * * Use Case 19: Binary Search for Bogie ID
 * * Description:
 * This class demonstrates searching for a specific bogie ID
 * using the Binary Search algorithm on sorted data.
 * * At this stage, the application:
 * - Creates sorted bogie ID array
 * - Defines search key
 * - Applies binary search logic
 * - Narrows search range each iteration
 * - Displays result
 */

public class UseCase19TrainConsistMgmt {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" UC19 - Binary Search for Bogie ID");
        System.out.println("==========================================");
        System.out.println();

        // Create array of bogie IDs
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        // Ensure data is sorted before binary search (precondition)
        Arrays.sort(bogieIds);

        // Search key
        String key = "BG309";

        // Display available bogies
        System.out.println("Sorted Bogie IDs:");
        for (String id : bogieIds) {
            System.out.println(id);
        }
        System.out.println();

        // ---- BINARY SEARCH LOGIC ----
        int low = 0;
        int high = bogieIds.length - 1;
        int indexFound = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            // Compare key with mid element using compareTo()
            int comparison = key.compareTo(bogieIds[mid]);

            if (comparison == 0) {
                indexFound = mid;
                break; // Stop when found
            } else if (comparison > 0) {
                low = mid + 1; // Adjust search range to the right half
            } else {
                high = mid - 1; // Adjust search range to the left half
            }
        }

        // Display the result
        if (indexFound != -1) {
            System.out.println("Bogie " + key + " found using Binary Search.");
        } else {
            System.out.println("Bogie " + key + " NOT found using Binary Search.");
        }
        System.out.println();

        System.out.println("UC19 search completed...");
    }
}