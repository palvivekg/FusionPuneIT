public class IncrementDecrementDemo{
	public static void main(String [] a){
	int number =10;
	System.out.println("Increment Operator :");
	System.out.println("Number is :"+number);

	number++; //number = number+1
	System.out.println("After inctrement Number :"+number);

	int number1 = number++; // number = 12, number1 = 11
	System.out.println("After number1 = number++");
	System.out.println("number :"+number);
	System.out.println("number1 :"+number1);

	number1=++number;
	System.out.println("After number1 = ++number");
	System.out.println("number :"+number);
	System.out.println("number1 :"+number1);

	number1 = number++ + number++ ;//13+14
	System.out.println("After number1= number++ + number++");
	System.out.println("number :" +number);//15
	System.out.println("number1 :"+number1);//27

	number1 = ++number + ++number;
	System.out.println("After number1= ++number + ++number");
	System.out.println("number :"+number );
	System.out.println("number1 :"+number1);



	}
}