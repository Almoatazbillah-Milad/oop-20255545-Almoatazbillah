
package javaapplication244;


public class JavaApplication244 {

    public static void main(String[] args) {
 
        PrintedBook book = new PrintedBook(2255 , " Book of books" , 2002 , "Me" , 150 );
        DigitalResource Dig1 = new DigitalResource(2165, "Second book of books", 2008 , "Text", 58);

        Dig1.displayInfo();
        book.displayInfo();
            System.out.println("");
        System.out.println(book.calculateLateFee(5));
        System.out.println(Dig1.calculateLateFee(5));
        
        System.out.println(book.calculateLateFee(5, 40));
        System.out.println(Dig1.calculateLateFee(5, 40));;
 

    } 
    
}
