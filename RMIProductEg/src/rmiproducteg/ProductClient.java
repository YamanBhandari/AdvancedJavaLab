/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rmiproducteg;

import java.rmi.Naming;
import java.util.Scanner;

public class ProductClient {
    public static void main(String[] args) {
        try {
            Product stub = (Product) Naming.lookup("rmi://localhost/ProductService");

            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter first number: ");
            double a = scanner.nextDouble();
            System.out.print("Enter second number: ");
            double b = scanner.nextDouble();

            double result = stub.multiply(a, b);
            System.out.println("Product: " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
