/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rmiproducteg;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ProductServer {
    public static void main(String[] args) {
        try {
            // Start RMI registry programmatically
            LocateRegistry.createRegistry(1099);

            // Create object and bind it
            ProductImpl obj = new ProductImpl();
            Naming.rebind("rmi://localhost/ProductService", obj);
            System.out.println("ProductService is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
