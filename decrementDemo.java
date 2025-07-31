public class decrementDemo{
	public static void main(String[]a){
	int num = 10;
	System.out.println("Decrement operatoer :");
	System.out.println("number is :"+num);
	num--;
	System.out.println("After num-- : num is :"+num);

	int num1 = num--;
	System.out.println("After num1 = num-- :");
	System.out.println("num :"+num);//5
	System.out.println("num1 :"+num1);//11

	 num1 = --num;
	System.out.println("After num1 = --num :");
	System.out.println("num :"+num);
	System.out.println("num1 :"+num1);

	num1= --num + --num;//6+5
	System.out.println("number = --num + --num :");
	System.out.println("num :"+num);//5
	System.out.println("num1 :"+num1);//11

	num1= num-- + num--;//5+4
	System.out.println("number = num-- +num-- :");
	System.out.println("num :"+num);//3
	System.out.println("num1 :"+num1);//9



	}
}