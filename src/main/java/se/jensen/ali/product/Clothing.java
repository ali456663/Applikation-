package se.jensen.ali.product;

public class Clothing extends Product {
    private String size;
    private String color;
    private String material;

    public Clothing(String articleNumber, String title, double price, String description, String size, String color, String material) {
        super(articleNumber, title, price, description);
        this.size = size;
        this.color = color;
        this.material = material;
    }

    @Override
    public String category() {
        return "Kläder";
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public String toString() {
        return super.toString() + String.format("\nStorlek: %s\nFärg: %s\nMaterial: %s", size, color, material);
    }
}
