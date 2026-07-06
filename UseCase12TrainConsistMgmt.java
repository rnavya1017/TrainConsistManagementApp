import java.util.ArrayList;
import java.util.List;

/**
 * ==============================================================
 * MAIN CLASS - UseCase12TrainConsistMgmt
 * ==============================================================
 * * Use Case 12: Safety Compliance Check for Goods Bogies
 */
public class UseCase12TrainConsistMgmt {

    // Goods Bogie model
    static class GoodsBogie {
        String type;
        String cargo;

        GoodsBogie(String type, String cargo) {
            this.type = type;
            this.cargo = cargo;
        }

        public String getType() {
            return type;
        }

        public String getCargo() {
            return cargo;
        }
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" UC12 - Safety Compliance Check for Goods Bogies ");
        System.out.println("==========================================");
        System.out.println();

        // Create goods bogie list
        List<GoodsBogie> goodsBogies = new ArrayList<>();
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Open", "Coal"));
        goodsBogies.add(new GoodsBogie("Box", "Grain"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Coal")); // Invalid combination triggering unsafe status

        // Display goods bogies in train
        System.out.println("Goods Bogies in Train:");
        for (GoodsBogie gb : goodsBogies) {
            System.out.println(gb.getType() + " -> " + gb.getCargo());
        }
        System.out.println();

        // ---- SAFETY VALIDATION USING STREAM & ALLMATCH ----
        // Apply conditional logic: If type is Cylindrical, only Petroleum is allowed.
        boolean isSafetyCompliant = goodsBogies.stream()
                .allMatch(bogie -> {
                    if ("Cylindrical".equalsIgnoreCase(bogie.getType())) {
                        return "Petroleum".equalsIgnoreCase(bogie.getCargo());
                    }
                    return true; // Other bogie types pass this specific rule
                });

        // Display whether the train is safety compliant
        System.out.println("Safety Compliance Status: " + isSafetyCompliant);
        if (isSafetyCompliant) {
            System.out.println("Train formation is SAFE.");
        } else {
            System.out.println("Train formation is NOT SAFE.");
        }
        System.out.println();

        System.out.println("UC12 safety validation completed...");
    }
}