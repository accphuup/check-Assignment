/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Admin
 */
public class CartItem {
   private Product product; 
   private int quantity; 
   private String size;
   public CartItem() {
    }
   
   public CartItem(Product p, int q, String s) 
    { 
        this.product=p;
    this.quantity=q; 
    this.size=s; 
    }
   
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    
    
    public double getTotal() 
    { 
        return product.getPrice() * quantity; 
    }
}
