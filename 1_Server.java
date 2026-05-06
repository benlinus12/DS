import java.rmi.*;
import java.rmi.registry.*;

public class Server {

    public static void main(String[] args) {

        try {

            // Create object
            ServerImpl serviceImpl = new ServerImpl();

            // Start RMI registry on port 1099
            LocateRegistry.createRegistry(1099);

            // Bind object
            Naming.rebind("rmi://localhost/Server", serviceImpl);

            System.out.println("Server started...");

        } catch (Exception e) {

            System.out.println(
                "Exception Occurred At Server! "
                + e.getMessage()
            );
        }
    }
}