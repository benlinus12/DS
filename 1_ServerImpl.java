import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject
        implements ServerIntf {

    protected ServerImpl() throws RemoteException {
        super();
    }

    public double Addition(double num1, double num2)
            throws RemoteException {
        return num1 + num2;
    }

    public double Substraction(double num1, double num2)
            throws RemoteException {
        return num1 - num2;
    }

    public double Multiplication(double num1, double num2)
            throws RemoteException {
        return num1 * num2;
    }

    public double Division(double num1, double num2)
            throws RemoteException {
        return num1 / num2;
    }
}