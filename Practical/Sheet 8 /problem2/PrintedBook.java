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
public class PrintedBook extends LibraryItem {
     private String author; 
     private int numberOfPages; 
     
     public PrintedBook (int itemId, String title , int publicationYear , String author , int numberOfPages ){
         super(itemId, title, publicationYear);
         this.author = author;
         this.numberOfPages = numberOfPages;
     }
    @Override
    public double calculateLateFee(int days){
        return days * 7;
    }
   
    public void  displayInfo(){
        super.displayInfo();
        System.out.print("Author : " + author + " | " + "Number of pages : " + numberOfPages);
    }
    
//    public void  String toString(){
//        
//    }
//    
   
}
