package demo;

public class ProductArray {
	public static void main(String[] args) {
		
		Product[] products = new Product[5];
		products[0] = new Product(101,"Mobile",15000,"Electronics");
		products[1] = new Product(102,"Laptop",78000,"Electronics");
		products[2] = new Product(103,"book",500,"Stationary");
		products[3] = new Product(104,"Pen",100,"Stationary");
		products[4] = new Product(105,"Tab",58000,"Electronics");
		
		System.out.println("Products details");
		for(int i=0;i<products.length;i++){//for access use for loop
		System.out.println("Id :"+products[i].getId());
		System.out.println("Name :"+products[i].getName());
		System.out.println("Price :"+products[i].getPrice());
		System.out.println("Category :"+products[i].getCategory());
		System.out.println("--------------------------------------------------");
		
		}
		
	}

}
