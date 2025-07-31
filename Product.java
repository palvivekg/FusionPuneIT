public class Product{
	private int productId;
	private String name;
	private float price;
	private String category;
	public void setProductId(int id){
		productId = id;
		 
	}
	public void setName(String n){
		name = n;
	}
	public  void setPrice(float p){
		price = p;
	}
	public  void setCategory(String c){
		category = c;
		//getter methods
	}
	public int getProductId(){
		return productId;
	}
	public  String getName(){
		return name;
	}
	public  float getPrice(){
		return price;
	}
	public  String getCategory(){
		return category;
	}

}