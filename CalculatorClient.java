import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

/* Client class for the calculator RMI service */
public class CalculatorClient {
    public static void main(String[] args) {
        // Use a single Scanner instance for the whole session
        Scanner scanner = new Scanner(System.in);

        try {
            // Locate the RMI registry on the server (localhost)
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Lookup the CalculatorService in the registry
            // Ensure you have the 'Calculator' interface compiled in your project
            Calculator calculator = (Calculator) registry.lookup("CalculatorService");

            System.out.println("--- RMI Calculator Client Started ---");
            
            System.out.print("Enter first value: ");
            int a = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter second value: ");
            int b = Integer.parseInt(scanner.nextLine());

            while (true) {
                System.out.println("\nOperations: Add, Sub, Mul, Div (or 'Exit' to quit)");
                System.out.print("Choice: ");
                String op = scanner.nextLine();

                if (op.equalsIgnoreCase("Exit")) {
                    break;
                }

                // Use .equalsIgnoreCase() for string comparison in Java
                if (op.equalsIgnoreCase("Add")) {
                    System.out.println("Result: " + calculator.add(a, b));
                } 
                else if (op.equalsIgnoreCase("Sub")) {
                    System.out.println("Result: " + calculator.subtract(a, b));
                } 
                else if (op.equalsIgnoreCase("Mul")) {
                    System.out.println("Result: " + calculator.multiply(a, b));
                } 
                else if (op.equalsIgnoreCase("Div")) {
                    if (b == 0) {
                        System.out.println("Error: Division by zero!");
                    } else {
                        System.out.println("Result: " + calculator.divide(a, b));
                    }
                } 
                else {
                    System.out.println("Invalid operation. Please try again.");
                }
            }
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}