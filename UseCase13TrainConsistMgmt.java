import java.util.ArrayList;
import java.util.List;

/**
 * ==============================================================
 * MAIN CLASS - UseCase13TrainConsistMgmt
 * ==============================================================
 * * Use Case 13: Performance Comparison (Loops vs Streams)
 
 */
public class UseCase13TrainConsistMgmt {

    // Bogie model
    static class Bogie {
        String type;
        int capacity;

        Bogie(String type, int capacity) {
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
        System.out.println(" UC13 - Performance Comparison (Loops vs Streams)");
        System.out.println("==========================================");
        System.out.println();

        // 1. Create large test dataset to make measurement meaningful
        List<Bogie> bogies = new ArrayList<>();
        String[] types = {"Sleeper", "AC Chair", "First Class", "General"};
        for (int i = 0; i < 50000; i++) {
            bogies.add(new Bogie(types[i % 4], 20 + (i % 60)));
        }

        // 2. Measure Loop-based filtering execution time
        long loopStart = System.nanoTime();
        
        List<Bogie> loopFiltered = new ArrayList<>();
        for (Bogie b : bogies) {
            if ("Sleeper".equals(b.getType()) && b.getCapacity() > 50) {
                loopFiltered.add(b);
            }
        }
        
        long loopEnd = System.nanoTime();
        long loopDuration = loopEnd - loopStart;

        // 3. Measure Stream-based filtering execution time
        long streamStart = System.nanoTime();
        
        List<Bogie> streamFiltered = bogies.stream()
                .filter(b -> "Sleeper".equals(b.getType()) && b.getCapacity() > 50)
                .toList(); // or .collect(Collectors.toList()) depending on compiler target
                
        long streamEnd = System.nanoTime();
        long streamDuration = streamEnd - streamStart;

        // 4. Display performance results matching execution style
        System.out.println("Loop Execution Time (ns): " + loopDuration);
        System.out.println("Stream Execution Time (ns): " + streamDuration);
        System.out.println();

        System.out.println("UC13 performance benchmarking completed...");
    }
}