public class  LocalVariableDemo{

	public static void main(String[] args) {
		int number =100; //local variable
		System.out.println("number is :"+number);
		for (int num =1;num<5;num++ ) { // num is local variable for loop
			System.out.println("num is :"+num);


	
			
		}
	
	//System.out.println("num is :"+num); //error , can't access num variable outside loop
		LocalVariableDemo demo = new LocalVariableDemo();
		demo.show(15);
		
		
	}
	//member function of LocalVariableDemo class
	 void show(int number){
		System.out.println("inside show (int) :");
		System.out.println("number is :"+number);

		
	}
void display(int number){
	//System.out.println("number is :"+number);//error


	
	}
}