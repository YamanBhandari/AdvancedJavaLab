
package rmiproducteg;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Product extends Remote {
    double multiply(double a, double b) throws RemoteException;
}

