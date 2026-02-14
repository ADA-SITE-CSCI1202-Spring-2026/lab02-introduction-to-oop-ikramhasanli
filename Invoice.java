package week03.invoice;

public class Invoice {
    private String partnumber;
    private String partdescription;
    private int itemquantity;
    private Double priceperitem;

    public Invoice(String partnumber, String partdescription, int itemquantity, Double priceperitem) {
        this.partnumber = partnumber;
        this.partdescription = partdescription;
        this.itemquantity = itemquantity;
        this.priceperitem = priceperitem;
    }

    public String getPartNumber() {
        return partnumber;
    }

    public String getPartDescription() {
        return partdescription;
    }

    public int getItemQuantity() {
        return itemquantity;
    }

    public Double getPricePerItem() {
        return priceperitem;
    }

    public Double getInvoiceAmount() {
        return itemquantity * priceperitem;
    }

    public void setPartNumber(String partNumber) {
        this.partnumber = partNumber;
    }

    public void setPartDescription(String partdescription) {
        this.partdescription = partdescription;
    }

    public void setItemQuantity(int itemquantity) {
        if (itemquantity < 0) {
            this.itemquantity = 0;
        } else {
            this.itemquantity = itemquantity;
        }
    }

    public void setPricePerItem(double priceperitem) {
        if (priceperitem < 0.0) {
            this.priceperitem = 0.0;
        } else {
            this.priceperitem = priceperitem;
        }
    }
}
