public class ProductTest{
	public static void main(String[] args) {
		//create object
		Product obj = new Product();

		//setting values
		obj.setProductId(1);
		obj.setName("Laptop");
		obj.setPrice(65000.00f);
		obj.setCategory("Electronics");

		//Displaying details by calling getter method
		System.out.println("Product details ");
		System.out.println("Product Id"+obj.getProductId());
		System.out.println("Name "+obj.getName());
        System.out.println("Product details "+obj.getPrice());
        System.out.println("Category "+obj.getCategory());
	}
}