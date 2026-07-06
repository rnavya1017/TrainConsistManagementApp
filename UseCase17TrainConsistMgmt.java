import java.util.Arrays;

/**
 * ==============================================================
 * MAIN CLASS - UseCase17TrainConsistMgmt
 * ==============================================================
 * * Use Case 17: Sort Bogie Names Using Arrays.sort()
 * * Description:
 * This class demonstrates sorting of bogie type names
 * alphabetically using Java's built-in Arrays.sort() method.
 * * At this stage, the application:
 * - Creates an array of bogie names
 * - Uses Arrays.sort() for sorting
 * - Displays sorted results

 */
public class UseCase17TrainConsistMgmt {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" UC17 - Sort Bogie Names Using Arrays.sort()");
        System.out.println("==========================================");
        System.out.println();

        // 1. User provides bogie type names
        String[] bogieNames = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};

        // Display original order formatted via Arrays.toString()
        System.out.println("Original Bogie Names:");
        System.out.println(Arrays.toString(bogieNames));
        System.out.println();

        // 2. System calls Arrays.sort() on the array
        // 3. Java internally sorts the values lexicographically (alphabetically)
        Arrays.sort(bogieNames);

        // 4. Sorted bogie names are displayed using Arrays.toString()
        System.out.println("Sorted Bogie Names (Alphabetical):");
        System.out.println(Arrays.toString(bogieNames));
        System.out.println();

        // 5. Program continues to finalization
        System.out.println("UC17 sorting completed...");
    }
}