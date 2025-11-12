package RestaurantManagerApp;

import java.util.ArrayList;
import java.util.Scanner;

public class Option2 {

    static Scanner s = new Scanner(System.in);
    public static void printRawProducts(ArrayList<Product> products) {
        for (Product p : products) {
           System.out.println();
           System.out.println(p.toString());
           System.out.println();
        }
    }



    public static int selectProductToEdit(ArrayList<Product> products) {
        int input = -1;
        boolean valid = false;
        do {
            System.out.println("Choose a product to edit by its ID, or type '1000' to return to the menu.");
            try {
                input = Integer.parseInt(s.nextLine());
                if (input == 1000) {
                	Main.renderMenu();
                }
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
        System.out.println();
        System.out.println("Type 'back' to get back to the main menu");
        System.out.println();
        while (true) {
        	String input = s.nextLine();
        	if (input.equalsIgnoreCase("n")) {
        		break;
        	}
        	if (input.equalsIgnoreCase("y")) {
        		return Option1.getProductName();
        	}
        	
        	if (input.equalsIgnoreCase("back")) {
        		Main.renderMenu();
        	} else {
        		System.out.println("Please enter y/n or 'back'.");
        	}
        }
        return currentName;
    }

    public static double doesUserWantToChangePrice(Product p) {
        double currentPrice = p.getPrice();
        System.out.println("Do you want to edit product's price? Y/N" + "\n" + p.getPrice());
        System.out.println("Type 'back' to get back to the main menu");
        while (true) {
        	String input = s.nextLine();
        	if (input.equalsIgnoreCase("n")) {
        		break;
        	}
        	if (input.equalsIgnoreCase("y")) {
        		return Option1.getProductPrice();
        	}
        	if (input.equalsIgnoreCase("back")) {
        		Main.renderMenu();
        	} else {
        		System.out.println("Please enter y/n or 'back'.");
        	}
        }
        return currentPrice;
    }

    public static String doesUserWantToChangeLocationOnMenu(Product p) {
        String currentLocationOnMenu = p.getLocationOnMenu();
        System.out.println("Do you want to edit product's location on menu? Y/N" + "\n" + p.getLocationOnMenu());
        System.out.println("Type 'back' to get back to the main menu");
        while (true) {
        	String input = s.nextLine();
        	if (input.equalsIgnoreCase("n")) {
        		break;
        	}
        	if (input.equalsIgnoreCase("y")) {
        		return Option1.getProductLocationOnMenu();
        	}
        	if (input.equalsIgnoreCase("back")) {
        		Main.renderMenu();
        	}
        	else {
        		System.out.println("Please enter y/n or 'back'.");
        	}
        }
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
