/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rmiproducteg;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class ProductImpl extends UnicastRemoteObject implements Product {
    public ProductImpl() throws RemoteException {
        super();
    }

    public double multiply(double a, double b) throws RemoteException {
        return a * b;
    }
}

