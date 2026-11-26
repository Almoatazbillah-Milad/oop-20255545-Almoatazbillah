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
public class DigitalResource extends LibraryItem {
     private String fileFormat; 
     private double fileSize; 
     
     public DigitalResource(int itemId, String title , int publicationYear , String fileFormat , double fileSize){
         super(itemId, title, publicationYear);
         this.fileFormat = fileFormat;
         this.fileSize = fileSize;
     }

    @Override
    public double calculateLateFee(int days) {
        return days * 3;
    }
   public void displayInfo(){
       super.displayInfo();
       System.out.print("File format : " + fileFormat + " | " + "File size : " + fileSize);
   }
     
 
  
    // displayInfo(), and toString() 
}
