public class ConditionalOperator{
	public static void main(String[]a){
	int number = 10;
	System.out.println("Number is :"+number);//10
    int number1 = (number<10) ? 20 :30;
    System.out.println("After number1 = number<10 ? 20:30 ");
    System.out.println("Number1 is : " +number1 );//30

     number1 = (number<=10) ? 20 :30;
    System.out.println("After number1 = number<=10 ? 20:30");
    System.out.println("Number1 is : " +number1 );//20

    int num1 = 10, num2 = 20;
    int max = (num1>num2) ? num1:num2;
    System.out.println("num1 :"+num1);
    System.out.println("num2 :"+num2);
    System.out.println("Maximum number is :"+max);
    
    


	}
}