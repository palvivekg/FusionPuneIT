public class IFElseLadderSmallest{
	public static void main(String[] args) {
		int num1 = 5,num2 =26,num3 = 30;
		if (num1<num2 && num1<num3) {
			System.out.println(num1+"is smallest");

		}
		else if(num2<num1 && num2<num3){
System.out.println(num2+"is smallest");

		}
		else{
			System.out.println(num3+"is smallest");

		}
	}
}