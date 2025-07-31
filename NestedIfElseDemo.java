public class NestedIfElseDemo{
	public static void main(String[]a){
	int num1 = 10, num2 = 20 , num3 = 30;
	System.out.println("num1 is :"+num1);
	System.out.println("num2 is :"+num2);
	System.out.println("num3 is :"+num3);
	if(num1 > num2){
	if(num1>num3){
	System.out.println(num1+" is greatest number !!!");

	}
	
	
	else{
System.out.println(num3+" is greatest number !!!");
	}
	}
	else{
	if(num2>num3){
	System.out.println(num2+" is greatest number !!!");

	}
	else{
	System.out.println(num3+" is greatest number !!!");
}
	}
	}
}