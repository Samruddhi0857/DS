import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            CalculatorImpl obj = new CalculatorImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("CalculatorService", obj);

            System.out.println("Server ready...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}
