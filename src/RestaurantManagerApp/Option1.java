package RestaurantManagerApp;

import java.util.Scanner;

public class Option1 {
    private static Scanner s = new Scanner(System.in);
    // input == 1 methods
    public static Product createProduct() {
        return new Product(getProductName(), getProductPrice(), getProductLocationOnMenu());
    }

    public static String getProductName() {

        System.out.println("Enter the name of product.");
        String productName = s.nextLine();
        return productName;
    }

    public static double getProductPrice() {
        System.out.println("Enter the price of the product (two decimal figures)");
        double productPrice = 0.0;
        boolean valid = false;
        do {
            try {
                productPrice = Double.parseDouble(s.nextLine());
                productPrice = Math.round(productPrice * 100.0) / 100.0;
                valid = true;
            } catch (Exception e) {
                System.out.println("Choose a valid number.");
            }
        } while (valid != true);
        return productPrice;
    }

    public static String getProductLocationOnMenu() {
        System.out.println("Will this item be a starter, main, dessert, drink or side?");
        System.out.println("Select a valid option");
        boolean valid = false;
        int input = 0;
        String locationOnMenu;
        do {
            System.out.println("1. Starter");
            System.out.println("2. Main");
            System.out.println("3. Dessert");
            System.out.println("4. Drink");
            System.out.println("5. Side");
            try {
                input = Integer.parseInt(s.nextLine());
                if (input > 0 && input <= 5) {
                    valid = true;
                }
            } catch (Exception e) {
                System.out.println("Invalid option.");
            }
        } while (valid != true);
        switch (input) {
            case 1:
                locationOnMenu = "Starter";
                break;
            case 2:
                locationOnMenu = "Main";
                break;
            case 3:
                locationOnMenu = "Dessert";
                break;
            case 4:
                locationOnMenu = "Drink";
                break;
            case 5:
                locationOnMenu = "Side";
                break;
            default:
                locationOnMenu = "N/A";
                break;
        }
        return locationOnMenu;
    }
}
