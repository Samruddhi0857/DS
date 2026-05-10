import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Calculator calc = (Calculator) registry.lookup("CalculatorService");

            Scanner sc = new Scanner(System.in);

            System.out.println("Welcome to RMI Calculator System");

            while (true) {
                System.out.println("\n1. Add");
                System.out.println("2. Subtract");
                System.out.println("3. Multiply");
                System.out.println("4. Divide");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                if (choice == 5) break;

                System.out.print("Enter first number: ");
                double x = sc.nextDouble();

                System.out.print("Enter second number: ");
                double y = sc.nextDouble();

                switch (choice) {
                    case 1:
                        System.out.println("Ans = " + x + " + " + y + " = " + calc.add(x, y));
                        break;
                    case 2:
                        System.out.println("Ans = " + x + " - " + y + " = " + calc.subtract(x, y));
                        break;
                    case 3:
                        System.out.println("Ans = " + x + " * " + y + " = " + calc.multiply(x, y));
                        break;
                    case 4:
                        System.out.println("Ans = " + x + " / " + y + " = " + calc.divide(x, y));
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

                System.out.println("-----------------------------------");
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}

