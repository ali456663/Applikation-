package se.jensen.ali;

import se.jensen.ali.product.Book;
import se.jensen.ali.product.Clothing;
import se.jensen.ali.product.Electronics;
import se.jensen.ali.product.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductManagementApp {
    private static final List<Product> products = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = getIntInput("Välj ett alternativ: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    listAllProducts();
                    break;
                case 3:
                    showProductInfo();
                    break;
                case 4:
                    running = false;
                    System.out.println("Avslutar applikationen. Hej då!");
                    break;
                default:
                    System.out.println("Ogiltigt val. Försök igen.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== PRODUKTADMINISTRATION ===");
        System.out.println("1. Lägg till produkt");
        System.out.println("2. Lista alla produkter");
        System.out.println("3. Visa information om en produkt");
        System.out.println("4. Avsluta applikationen");
        System.out.println("==============================");
    }

    private static void addProduct() {
        System.out.println("\n--- Lägg till produkt ---");
        System.out.println("Välj produkttyp:");
        System.out.println("1. Bok");
        System.out.println("2. Elektronik");
        System.out.println("3. Kläder");

        int typeChoice = getIntInput("Ange produkttyp (1-3): ");

        if (typeChoice < 1 || typeChoice > 3) {
            System.out.println("Ogiltig produkttyp!");
            return;
        }

        System.out.print("Ange artikelnummer: ");
        String articleNumber = scanner.nextLine();

        System.out.print("Ange titel: ");
        String title = scanner.nextLine();

        double price = getDoubleInput("Ange pris: ");

        System.out.print("Ange beskrivning: ");
        String description = scanner.nextLine();

        Product product = null;

        switch (typeChoice) {
            case 1:
                System.out.print("Ange författare: ");
                String author = scanner.nextLine();
                int pages = getIntInput("Ange sidantal: ");
                product = new Book(articleNumber, title, price, description, author, pages);
                break;

            case 2:
                System.out.print("Ange märke: ");
                String brand = scanner.nextLine();
                int warranty = getIntInput("Ange garantitid (månader): ");
                product = new Electronics(articleNumber, title, price, description, brand, warranty);
                break;

            case 3:
                System.out.print("Ange storlek: ");
                String size = scanner.nextLine();
                System.out.print("Ange färg: ");
                String color = scanner.nextLine();
                System.out.print("Ange material: ");
                String material = scanner.nextLine();
                product = new Clothing(articleNumber, title, price, description, size, color, material);
                break;
        }

        if (product != null) {
            products.add(product);
            System.out.println("Produkten har lagts till!");
        }
    }

    private static void listAllProducts() {
        System.out.println("\n--- Alla produkter ---");

        if (products.isEmpty()) {
            System.out.println("Inga produkter finns registrerade.");
            return;
        }

        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            System.out.printf("%d. %s (%s) - %.2f kr\n",
                    i + 1, product.getTitle(), product.category(), product.getPrice());
        }
    }

    private static void showProductInfo() {
        System.out.println("\n--- Visa produktinformation ---");

        if (products.isEmpty()) {
            System.out.println("Inga produkter finns registrerade.");
            return;
        }

        System.out.print("Ange artikelnummer: ");
        String articleNumber = scanner.nextLine();

        Product foundProduct = null;
        for (Product product : products) {
            if (product.getArticleNumber().equalsIgnoreCase(articleNumber)) {
                foundProduct = product;
                break;
            }
        }

        if (foundProduct != null) {
            System.out.println("\n" + foundProduct);
        } else {
            System.out.println("Ingen produkt hittades med artikelnummer: " + articleNumber);
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ogiltigt nummer. Försök igen.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ogiltigt nummer. Försök igen.");
            }
        }
    }
}
