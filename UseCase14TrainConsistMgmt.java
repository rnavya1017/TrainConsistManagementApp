/**
 * ==============================================================
 * MAIN CLASS - UseCase14TrainConsistMgmt
 * ==============================================================
 * * Use Case 14: Handle Invalid Bogie Capacity (Custom Exception)
 * * Description:
 * This class prevents creation of passenger bogies
 * with invalid seating capacity using a custom exception.
 * * At this stage, the application:
 * - Defines a custom exception
 * - Validates capacity inside constructor
 * - Throws exception if capacity <= 0
 * - Prevents invalid bogie creation
 * - Continues execution safely
 */
public class UseCase14TrainConsistMgmt {

    // ---- CUSTOM EXCEPTION ----
    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

    // Passenger Bogie model with validation
    static class PassengerBogie {
        private String type;
        private int capacity;

        public PassengerBogie(String type, int capacity) throws InvalidCapacityException {
            // Throw exception when capacity is less than or equal to zero
            if (capacity <= 0) {
                throw new InvalidCapacityException("Capacity must be greater than zero");
            }
            this.type = type;
            this.capacity = capacity;
        }

        public String getType() {
            return type;
        }

        public int getCapacity() {
            return capacity;
        }
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" UC14 - Handle Invalid Bogie Capacity");
        System.out.println("==========================================");
        System.out.println();

        // Attempting to create a valid bogie configuration
        try {
            PassengerBogie validBogie = new PassengerBogie("Sleeper", 72);
            System.out.println("Created Bogie: " + validBogie.getType() + " -> " + validBogie.getCapacity());
        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Attempting to create an invalid bogie configuration (triggering the custom exception)
        try {
            PassengerBogie invalidBogie = new PassengerBogie("AC Chair", 0);
            System.out.println("Created Bogie: " + invalidBogie.getType() + " -> " + invalidBogie.getCapacity());
        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();
        System.out.println("UC14 exception handling completed...");
    }
}