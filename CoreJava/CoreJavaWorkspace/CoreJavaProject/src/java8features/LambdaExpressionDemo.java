package java8features;

public class LambdaExpressionDemo {
	public static void main(String[] args) {
		MyInterface1 obj1 = (message) ->{
			System.out.println("Inside print(String) in LambdaExpression!!");
			System.out.println("Message is : "+message);
		};
		obj1.print("Hello");
		
		MyInterface obj2 = msg -> System.out.println("show() in LambdaExpression!!! Message is :"+msg);
		obj2.show("Hi");
		
	 MyInterface2 obj3 = () -> System.out.println("display() in LambdaExpression!!");
	 obj3.display();
	 
	 System.out.println("-----------------------------");
	 MyInterface3 obj4 = (message, number) ->{
	     System.out.println("inside display (String,int) In LambdaExpressionDemo!!");
		 System.out.println("Messsage is :"+message);
		 System.out.println("Number is :"+number);
		 
	 };
	 obj4.display("Welcome To LamdaExpression", 10);
	 System.out.println("------------------------------------");
	 
	 Calculator obj5 = (num1,num2) -> {return (num1+num2);};
	 int  result = obj5.add(10, 20);
	 System.out.println("Addition Result of 10 and 20 : "+result);
		 
	 System.out.println("------------------------------------");
	 
	 Calculator obj6 = (n1,n2) -> n1+n2;
	 result = obj6.add(50, 20);
	 System.out.println("Addition Result of 50 and 20 : "+result);
	 
	}
	
		
	

}
