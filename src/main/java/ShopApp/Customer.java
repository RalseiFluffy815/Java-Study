/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ShopApp;

/**
 *
 * @author ubuntu
 */
public class Customer {
    String name;
    String[] products = new String[10];
    private int count = 0;
    
    protected Customer(String name){
        this.name = name;
    }
    
    protected String getName(){
        return this.name;
    }
    
    protected String[] getProductList(){
        return this.products;
    }
    
    protected void addProduct(String product){
        int len = this.products.length;
        if(this.count < len){
            this.products[count] = product;
            this.count++;
            System.out.println("Added product");
        }else{
            System.out.println("Product list is full");
        }
    }
    
    protected String[] getCustomerProducts(){
        return this.products;
    }
}
