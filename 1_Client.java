import java.rmi.*;
import java.util.*;

public class Client {

    public static void main(String[] args) {

        try {

            Scanner sc = new Scanner(System.in);

            String serverURL = "rmi://localhost/Server";

            ServerIntf serverIntf =
                (ServerIntf) Naming.lookup(serverURL);

            System.out.println("Enter First Number:");
            double num1 = sc.nextDouble();

            System.out.println("Enter Second Number:");
            double num2 = sc.nextDouble();

            System.out.println("First Number Is: " + num1);
            System.out.println("Second Number Is: " + num2);

            System.out.println("--------------Result--------------");

            System.out.println("Addition Is: "
                    + serverIntf.Addition(num1, num2));

            System.out.println("Subtraction Is: "
                    + serverIntf.Substraction(num1, num2));

            System.out.println("Multiplication Is: "
                    + serverIntf.Multiplication(num1, num2));

            System.out.println("Division Is: "
                    + serverIntf.Division(num1, num2));

            sc.close();

        } catch (Exception e) {

            System.out.println(
                "Exception Occurred At Client! "
                + e.getMessage()
            );
        }
    }
}