package week03.invoice;

public class InvoiceTest {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("RES-100-235", "Resistor", 30, 0.05);

        System.out.print("The name of the part needed for Physics 2 Lab is: ");
        System.out.print(invoice.getPartDescription());
        invoice.setPartNumber("IND-200-123");
        invoice.setPartDescription("Inductor");
        invoice.setItemQuantity(35);
        invoice.setPricePerItem(0.03);

        System.out.println();

        System.out.print("The updated name of the part needed for Physics 2 Lab is: ");
        System.out.print(invoice.getPartDescription());


    }
}
