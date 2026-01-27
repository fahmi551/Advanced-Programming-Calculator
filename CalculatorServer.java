import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/* Server class for the calculator RMI service */
public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Create an instance of the Calculator implementation
            Calculator calculator = new CalculatorImp();

            // Create and export the RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind the calculator instance to the name "CalculatorService"
            registry.rebind("CalculatorService", calculator);

            System.out.println("Calculator RMI Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
