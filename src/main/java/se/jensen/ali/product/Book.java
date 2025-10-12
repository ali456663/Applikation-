package se.jensen.ali.product;

public class Book extends Product {
    private String author;
    private int pages;

    public Book(String articleNumber, String title, double price, String description, String author, int pages) {
        super(articleNumber, title, price, description);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public String category() {
        return "Bok";
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return super.toString() + String.format("\nFörfattare: %s\nSidantal: %d", author, pages);
    }
}
