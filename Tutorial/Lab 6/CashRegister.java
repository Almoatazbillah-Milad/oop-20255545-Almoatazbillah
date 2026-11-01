
package javaapplication69;

public class CashRegister {
    
    
    private double itemCount = 0;
            
    
    private double totalPrice = 0;
    
    public void addItem(double price){
        
        totalPrice += price;
        itemCount+= 1;
    }
    
    public void clear(){
        itemCount =  0;
        totalPrice = 0;
    }

    public void setItemCount(double itemCount) {
        this.itemCount = itemCount;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getItemCount() {
        return itemCount;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    
    
    public CashRegister() {
        
        totalPrice = 0;
        itemCount = 0;
             
        
    }
    
    public CashRegister(double totalPrice , double ItemCount){
        
        this.totalPrice = totalPrice;
        this.itemCount = itemCount;
        
        
    }
    
}
