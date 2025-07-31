public class BitwiseDemo{
	public static void main(String [] args){

	int num1 = 10, num2 = 4;
	int num3 = 15, num4 = 3;
	System.out.println("Bitwise demo :");
	System.out.println("Bitwise AND :");
	System.out.println(num1+"&" +num2+ ":" +(num1 & num2)); //10 & 4 : 0
	System.out.println(num3+"&" +num4+ ":" +(num3 & num4));
    System.out.println("("+num1+" < 10) & ("+num2+" < 6) : "+((num1 <10) & (num2 < 6))); //(10<10) & (4<6) : false
    System.out.println("Bitwise demo :");

	System.out.println("Bitwise OR :");
	System.out.println(num1+"|" +num2+ ":" +(num1 | num2)); //10 & 4 : 14
	System.out.println(num3+"|" +num4+ ":" +(num3 | num4));
	System.out.println("("+num1+" < 10) | ("+num2+" < 6) : "+((num1 <10) | (num2 < 6))); //(10<10) & (4<6) : True
    
    System.out.println("Bitwise EX-OR :");
	System.out.println(num1+"^" +num2+ ":" +(num1 ^ num2));//10 & 4 : 14
	System.out.println(num3+"^" +num4+ ":" +(num3 ^ num4));
	System.out.println("("+num1+" < 10) ^ ("+num2+" < 6) : "+((num1 <10) ^ (num2 < 6)));//(10<10) & (4<6) : True
    
    System.out.println("Bitwise Left shift :");
	System.out.println(num1+"<<" +num2+ ":" +(num1 << num2));
    System.out.println(num3+"<<" +num4+ ":" +(num3 << num4));
    
    System.out.println("Bitwise Right shift :");
	System.out.println(num1+">>" +num2+ ":" +(num1 >> num2));
    System.out.println(num3+">>" +num4+ ":" +(num3 >> num4));
	}
}