package RestaurantManagerApp;

import java.util.ArrayList;
import java.util.Scanner;

public class Option2 {

    static Scanner s = new Scanner(System.in);
    public static void printRawProducts(ArrayList<Product> products) {
        for (Product p : products) {
           System.out.println(p.toString());
        }
    }



    public static int selectProductToEdit(ArrayList<Product> products) {
        int input = -1;
        boolean valid = false;
        do {
            System.out.println("Choose a product to edit by its ID");
            try {
                input = Integer.parseInt(s.nextLine());
                if (input >= 0 && input <= products.size()) {
                    valid = true;
                }
            } catch (Exception e) {
                System.out.println("Enter a valid ID.");
            }
        } while (valid != true);

        return input;
    }

    public static Product findProductById(ArrayList<Product> products, int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        System.out.println("This product does not exist.");
        return null;
    }


    public static String doesUserWantToChangeNames(Product p) {
        String currentName = p.getName();
        System.out.println("Do you want to edit product's name? Y/N" + "\n" + p.getName());
        System.out.println("Type 'back' to get back to the main menu");
        boolean valid = false;
        do {
            String input = s.nextLine();
            if (input.toLowerCase() == "y") {
                valid = true;
                return Option1.getProductName();
            } else if (input.toLowerCase() == "n") {
                valid = true;
            } else if (input.toLowerCase() == "back") {
                valid = true;
                Main.renderMenu();
            } else {
                System.out.println("Invalid option. Please choose Y/N");
            }
        } while (valid != true);
        return currentName;
    }

    public static double doesUserWantToChangePrice(Product p) {
        double currentPrice = p.getPrice();
        System.out.println("Do you want to edit product's price? Y/N" + "\n" + p.getPrice());
        System.out.println("Type 'back' to get back to the main menu");
        boolean valid = false;
        do {
            String input = s.nextLine();
            if (input.toLowerCase() == "y") {
                return Option1.getProductPrice();
            } else if (input.toLowerCase() == "n") {
                valid = true;
            } else if (input.toLowerCase() == "back") {
                Main.renderMenu();
            } else {
                System.out.println("Invalid option. Please choose Y/N");
            }
        } while (valid != true);
        return currentPrice;
    }

    public static String doesUserWantToChangeLocationOnMenu(Product p) {
        String currentLocationOnMenu = p.getLocationOnMenu();
        System.out.println("Do you want to edit product's price? Y/N" + "\n" + p.getPrice());
        System.out.println("Type 'back' to get back to the main menu");
        boolean valid = false;
        do {
            String input = s.nextLine();
            if (input.toLowerCase() == "y") {
                return Option1.getProductLocationOnMenu();
            } else if (input.toLowerCase() == "n") {
                valid = true;
            } else if (input.toLowerCase() == "back") {
                Main.renderMenu();
            } else {
                System.out.println("Invalid option. Please choose Y/N");
            }
        } while (valid != true);
        return currentLocationOnMenu;
    }

    public static Product editProduct(Product p) {
        String name = doesUserWantToChangeNames(p);
        double price = doesUserWantToChangePrice(p);
        String locationOnMenu = doesUserWantToChangeLocationOnMenu(p);

        p.setName(name);
        p.setPrice(price);
        p.setLocationOnMenu(locationOnMenu);
        return p;
    }
}
