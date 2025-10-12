package se.jensen.ali.product;

public class Electronics extends Product {
    private String brand;
    private int warrantyMonths;

    public Electronics(String articleNumber, String title, double price, String description, String brand, int warrantyMonths) {
        super(articleNumber, title, price, description);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String category() {
        return "Elektronik";
    }

    public String getBrand() {
        return brand;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    @Override
    public String toString() {
        return super.toString() + String.format("\nMärke: %s\nGaranti: %d månader", brand, warrantyMonths);
    }
}
