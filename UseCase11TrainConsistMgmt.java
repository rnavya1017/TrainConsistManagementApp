import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ==============================================================
 * MAIN CLASS - UseCase11TrainConsistMgmt
 * ==============================================================
 * * Use Case 11: Validate Train ID and Cargo Code
 * * Description:
 * This class validates input formats using Regular Expressions.
 * * At this stage, the application:
 * - Accepts Train ID input
 * - Accepts Cargo Code input
 * - Applies regex validation
 * - Displays validation result
 * * This maps format validation logic using Pattern matching.
 */
public class UseCase11TrainConsistMgmt {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" UC11 - Validate Train ID and Cargo Code");
        System.out.println("==========================================");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        // Accept input
        System.out.print("Enter Train ID (Format: TRN-1234): ");
        String trainId = scanner.nextLine();

        System.out.print("Enter Cargo Code (Format: PET-AB): ");
        String cargoCode = scanner.nextLine();
        System.out.println();

        // ---- DEFINE REGEX RULES ----
        // Train ID: Matches exact "TRN-" followed by exactly 4 digits
        String trainIdRegex = "^TRN-\\d{4}$";
        
        // Cargo Code: Matches exactly 3 uppercase letters, a hyphen, and exactly 2 uppercase letters
        String cargoCodeRegex = "^[A-Z]{3}-[A-Z]{2}$";

        // Create Pattern objects
        Pattern trainIdPattern = Pattern.compile(trainIdRegex);
        Pattern cargoCodePattern = Pattern.compile(cargoCodeRegex);

        // Create Matcher objects for user input
        Matcher trainIdMatcher = trainIdPattern.matcher(trainId);
        Matcher cargoCodeMatcher = cargoCodePattern.matcher(cargoCode);

        // Use matches() to validate input formats
        boolean isTrainIdValid = trainIdMatcher.matches();
        boolean isCargoCodeValid = cargoCodeMatcher.matches();

        // Display validation results
        System.out.println("Validation Results:");
        System.out.println("Train ID Valid: " + isTrainIdValid);
        System.out.println("Cargo Code Valid: " + isCargoCodeValid);
        System.out.println();

        System.out.println("UC11 validation completed...");
        
        scanner.close();
    }
}