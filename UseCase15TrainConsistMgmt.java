/**
 * ==============================================================
 * MAIN CLASS - UseCase15TrainConsistMgmt
 * ==============================================================
 * * Use Case 15: Safe Cargo Assignment Using try-catch-finally
 * * Description:
 * This class safely assigns cargo to goods bogies 
 * while handling unsafe combinations using structured 
 * exception handling blocks.
 */
public class UseCase15TrainConsistMgmt {

    // ---- CUSTOM RUNTIME EXCEPTION ----
    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    // Goods Bogie model
    static class GoodsBogie {
        private String shape;
        private String cargo;

        public GoodsBogie(String shape) {
            this.shape = shape;
        }

        public String getShape() {
            return shape;
        }

        public String getCargo() {
            return cargo;
        }

        // Assign cargo with safety validation
        public void assignCargo(String cargo) {
            try {
                // Rule: Rectangular bogie cannot carry petroleum
                if ("Rectangular".equalsIgnoreCase(this.shape) && "Petroleum".equalsIgnoreCase(cargo)) {
                    throw new CargoSafetyException("Error: Unsafe cargo assignment!");
                }
                this.cargo = cargo;
                System.out.println("Cargo assigned successfully -> " + this.cargo);
            } catch (CargoSafetyException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Cargo validation completed for " + this.shape + " bogie");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" UC15 - Safe Cargo Assignment");
        System.out.println("==========================================");
        System.out.println();

        // Scenario 1: Safe assignment scenario (Cylindrical bogie carrying Petroleum)
        GoodsBogie bogie1 = new GoodsBogie("Cylindrical");
        bogie1.assignCargo("Petroleum");
        System.out.println();

        // Scenario 2: Unsafe assignment scenario (Rectangular bogie trying to carry Petroleum)
        GoodsBogie bogie2 = new GoodsBogie("Rectangular");
        bogie2.assignCargo("Petroleum");
        System.out.println();

        System.out.println("UC15 runtime handling completed...");
    }
}