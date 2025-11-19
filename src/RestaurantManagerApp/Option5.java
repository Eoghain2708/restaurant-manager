package RestaurantManagerApp;

import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.List;

public class Option5 {
    public static void printProducts(ArrayList<Product> products) {
    	Map<String, List<Product>> grouped = products.stream().
    			collect(Collectors.groupingBy(Product::getLocationOnMenu));
    	
    	List<String> order = List.of("Starter", "Main", "Dessert", "Drink", "Side");
    	
    	for (String category : order) {
    		System.out.println(category.substring(0, 1).toUpperCase() + category.substring(1) + "s:");
    		List<Product> section = grouped.get(category);
    		if (section != null) {
    			for (Product p : section) {
    				p.toMenuString();
    			}
    		}
    		System.out.println();
    	}
    }
    
    
}
