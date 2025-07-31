public class SwitchcaseDemo{
	public static void main(String[]a){

	int number = 100;
switch(number){
	case 100 :
	System.out.println("number is 100 !!!");
	break;
	case 200 :
	System.out.println(" number is 200!!!");
	break;
	case 300 :
	System.out.println("number is 300 !!!");
	break;
	case 400 :
	System.out.println("number is 400 !!!");
	break; 
	case 500 :
	System.out.println("number is 500 !!!");
	break;
	default :
	System.out.println("Number is Not between 1000,200,300,400 and 500!!!");
	}
	char ch = 'a';
	switch(ch){
	default :
		System.out.println("Character is Not between a,b and c!!!");
		break;
	case 'a' :
		System.out.println("Character is a !!!");
		break;
	case 'b' :
		System.out.println("Character is b !!!");
		break;
	case 'c' :
		System.out.println("Character is c !!!");
		break;
	}
}
}