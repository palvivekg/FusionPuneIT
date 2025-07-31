public class BreakContinueDemo{
	public static void main(String[] args) {
		System.out.println("Break statment :");
		
		for (int number = 0;number<5;number++ ) {
			System.out.println("hello");
			if(number==2){
				break;
			}
			System.out.println("hii");
		}
		System.out.println("continue statment :");
		for (int number =0;number<5;number++ ) {
			System.out.println("Welcome :");
			if(number==2){
				continue;
			}
			System.out.println("by :");
		}
		}
	}
