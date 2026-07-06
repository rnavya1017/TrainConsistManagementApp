import java.util.LinkedHashSet;
import java.util.Set;

/**
 * =======================================================
 * MAIN CLASS - UseCase5TrainConsistMgmt
 * =======================================================
 * * Use Case 5: Preserve Insertion Order of Bogies
 */
public class UseCase5TrainConsistMgmt {

    public static void main(String[] args) {
        
        System.out.println("=========================================");
        System.out.println(" UC5 - Preserve Insertion Order of Bogies ");
        System.out.println("=========================================\n");

        // LinkedHashSet preserves order and ensures uniqueness
        Set<String> formation = new LinkedHashSet<>();

        // Key Requirements: Attach bogies such as: Engine, Sleeper, Cargo, Guard
        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");

        // Key Requirements: Attempt to attach a duplicate bogie intentionally (e.g., Sleeper again)
        formation.add("Sleeper");

        // Display the final formation order matching the required output format
        System.out.println("Final Train Formation:");
        System.out.println(formation);
        System.out.println();
        
        System.out.println("Note:");
        System.out.println("LinkedHashSet preserves insertion order and removes duplicates automatically.");
        System.out.println();
        
        System.out.println("UC5 formation setup completed...");
    }
}