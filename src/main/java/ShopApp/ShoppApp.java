/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ShopApp;

import ShopApp.Customer;

/**
 *
 * @author ubuntu
 */
public class ShoppApp {
    
    public static void grettins(String customerName){
        System.out.println("Hola " + customerName + ", vuelve pronto");
    }
    
    public static void main(String[] args){
        Customer c1 = new Customer("pedro");
        grettins(c1.getName());
        c1.addProduct("Ram memory");
        String[] products = c1.getProductList();
        for(String p : products){
            if(p == null){
                continue;
            }
            System.out.println(p);
        }
    }
}
