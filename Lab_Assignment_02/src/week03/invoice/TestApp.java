package week03.invoice;

public class TestApp {
    public static void main(String[] args) {

        Invoice invoice = new Invoice("A101", "Hammer", 5, 10.5);

        System.out.println("Part Number: " + invoice.getPartNumber());
        System.out.println("Description: " + invoice.getPartDescription());
        System.out.println("Quantity: " + invoice.getQuantity());
        System.out.println("Price per item: " + invoice.getPricePerItem());
        System.out.println("Total Invoice Amount: " + invoice.getInvoiceAmount());

        invoice.setQuantity(-3);
        invoice.setPricePerItem(-50);

        System.out.println("\nAfter setting invalid values:");
        System.out.println("Quantity: " + invoice.getQuantity());
        System.out.println("Price per item: " + invoice.getPricePerItem());
        System.out.println("Total Invoice Amount: " + invoice.getInvoiceAmount());
    }
}
