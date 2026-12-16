public class JavaApplication1 {
    public static void main(String[] args) {
        Invoice inv = new Invoice();
        System.out.println("Old price  " + inv.getTotalInvoice());

        inv.setDiscount(5.5);
        inv.setTotalInvoice(200.0);

        double newPrice = inv.calculateDiscountPrice();
        System.out.println("Old price after: " + inv.getTotalInvoice());
        System.out.println("New price w disc: " + newPrice);
    }
}
