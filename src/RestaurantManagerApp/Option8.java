package RestaurantManagerApp;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.PrintWriter;

public class Option8 {
	static Scanner s = new Scanner(System.in);
	private final static int MENU_SPACING = 25;
    private final static String LEFT_JUSTIFIED_NAME = "%-"+MENU_SPACING+"s";
    private final static  String RIGHT_JUSTIFIED_PRICE = "%"+MENU_SPACING+"s";
	
	public static String getFileName() {
		System.out.println("Enter the name of the file: _______.txt");
		return s.nextLine();
	}
	
	public static File createFile (String fileName) throws IOException {
		File file = null;
		try {
			file = new File(fileName+".txt");
			if (!file.exists()) {
				file.createNewFile();
				System.out.println(file.getAbsolutePath());
			} else {
				System.out.println("File already exists. Please choose another name.");
				createFile(getFileName());
			}
		 } catch(IOException e) { 
			System.out.println("Error creating file");
		 }
		return file;
	}
	
	
	
	public static void getWritableData(ArrayList<Product> products, File file) {
		FileWriter fw = null;
		try {
			fw = new FileWriter (file, true);
			BufferedWriter bw = new BufferedWriter(fw);
			PrintWriter out = new PrintWriter(bw);
			Map<String, List<Product>> grouped = products.stream().
	    			collect(Collectors.groupingBy(Product::getLocationOnMenu));
	    	
	    	List<String> order = List.of("Starter", "Main", "Dessert", "Drink", "Side");
	    	
	    	
	    	for (String category : order) {
	    		out.println(category.substring(0, 1).toUpperCase() + category.substring(1) + "s:");
	    		List<Product> section = grouped.get(category);
	    		if (section != null) {
	    			for (Product p : section) {
	    				out.printf(LEFT_JUSTIFIED_NAME + RIGHT_JUSTIFIED_PRICE, p.getName(), p.getPrice() + "\n");
	    			}
	    		}
	    	}
	    	out.close();
		} catch (IOException e) {
			System.out.println("Error writing to file.");
			e.printStackTrace();
		}
		
		
    	
    }
}