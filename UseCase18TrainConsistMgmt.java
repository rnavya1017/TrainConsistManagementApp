/**
 * ==============================================================
 * MAIN CLASS - UseCase18TrainConsistMgmt
 * ==============================================================
 * * Use Case 18: Linear Search for Bogie ID
 * * Description:
 * This class demonstrates searching for a specific bogie ID
 * using a simple Linear Search algorithm.
 * * At this stage, the application:
 * - Creates an array of bogie IDs
 * - Accepts a search key
 * - Traverses array sequentially
 * - Stops when match is found
 * - Displays search result
 */
public class UseCase18TrainConsistMgmt {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" UC18 - Linear Search for Bogie ID");
        System.out.println("==========================================");
        System.out.println();

        // Create array of bogie IDs
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        // Bogie ID to search
        String searchId = "BG309";

        // Display all bogies
        System.out.println("Available Bogie IDs:");
        for (String id : bogieIds) {
            System.out.println(id);
        }
        System.out.println();

        // ---- LINEAR SEARCH LOGIC ----
        // Traverse each element sequentially
        boolean found = false;

        for (String id : bogieIds) {
            // Compare each ID using equals()
            if (id.equals(searchId)) {
                found = true;
                break; // Stop when a match is found
            }
        }

        // Display result
        if (found) {
            System.out.println("Bogie " + searchId + " found in train consist.");
        } else {
            System.out.println("Bogie " + searchId + " NOT found in train consist.");
        }
        System.out.println();

        System.out.println("UC18 search completed...");
    }
}