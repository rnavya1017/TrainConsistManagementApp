import java.util.ArrayList;
import java.util.List;

public class UseCase10TrainConsistMgmt {

    // Reusing Bogie model
    static class Bogie {
        private String name;
        private int capacity;

        public Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        public String getName() {
            return name;
        }

        public int getCapacity() {
            return capacity;
        }
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" UC10 - Count Total Seats in Train");
        System.out.println("==========================================");
        System.out.println();

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper", 70));

        // Display bogies
        System.out.println("Bogies in Train:");
        for (Bogie b : bogies) {
            System.out.println(b.getName() + " -> " + b.getCapacity());
        }
        System.out.println();

        // ---- AGGREGATE USING REDUCE ----
        // map() extracts capacity field from Bogie object
        // reduce() aggregates the values into a single total
        int totalCapacity = bogies.stream()
                                  .map(Bogie::getCapacity)
                                  .reduce(0, Integer::sum);

        // Display total seat count
        System.out.println("Total Seating Capacity of Train: " + totalCapacity);
        System.out.println();
        System.out.println("UC10 aggregation completed...");
    }
}