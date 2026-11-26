/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication244;

/**
 *
 * @author Student
 */
public class LibraryItem {
    private int itemId; 
    private String title; 
    private int publicationYear; 

    public LibraryItem(int itemId, String title , int publicationYear){
        this.itemId = itemId;
        this.title = title;
        this.publicationYear = publicationYear;
    }
    public double calculateLateFee(int days) { 
        return days * 5; 
} 

    public  double calculateLateFee(int days , int discount){
        double total = calculateLateFee(days);
        return total - (total*discount / 100);
    }
    public int getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }
    public void displayInfo(){
        System.out.println("Item ID : " + itemId + " | " + "Title : " +  title + " | " + "Publication Year : " + publicationYear + " ");
    }
            
    
}
