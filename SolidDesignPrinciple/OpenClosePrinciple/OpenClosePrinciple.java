package OpenClosePrinciple;

import java.util.ArrayList;
import java.util.List;

class Product{
	int productId;
	String productName;
	double price;
	
	public Product(int productId, String productName, double price ) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}
	public double getPrice() {
		return this.price;
	}
	
	public String getProductName() {
		return this.productName;
	}
	
}

class Cart{
	List<Product> products = new ArrayList<>();
	
	public List<Product> getProducts(Product p) {
		return products;
	}
	
	public void addProduct(List<Product> p) {
		for(Product prod : p) {
		products.add(prod);
		}
	}
	
	public double calculateTotalPrice() {
		double totalCost =0;
		for(Product p : products) {
			totalCost += p.getPrice();
		}
		return totalCost;
	}
			
}

class PrintInvoice{
	
	public String printBill(List<Product> product) {
		String totalItems ="";
		for(Product p : product) {
			totalItems += p.getProductName() +" :\t"+ p.getPrice() +"\n";
			
		}
		return "\t \t INVOICE \n"+" ---------------------------------------\n"+ totalItems+"----------------------------------------";
	}
	
}

interface Persistance{
	String save();
}

class SaveToDB implements Persistance{

	@Override
	public String save() {
		return "Data is saving to DB......";
	}
	
}

class SaveToFile implements Persistance{

	@Override
	public String save() {
		return "Data is saving in the file.....";
	}
	
}
public class OpenClosePrinciple {
	
	public static void main(String[] args) {
		
	List<Product> products = new ArrayList<>();
	
	products.add(new Product(1,"Short Kurti",400));
	products.add(new Product(2,"Blue Jeans",1300));
	
	//Adding products to the cart
	Cart cart = new Cart();
	cart.addProduct(products);
	
	
	//Printing the invoice
	PrintInvoice print = new PrintInvoice();
	System.out.println(print.printBill(products));
	System.out.println("Total price : \t"+cart.calculateTotalPrice());
	System.out.println("-------------------------------------------");
	
	//This is the game changer in this Open Close Principle so you don't need to change the application logic
	Persistance p = new SaveToDB();
	System.out.println(p.save());
	
	
	}

}
