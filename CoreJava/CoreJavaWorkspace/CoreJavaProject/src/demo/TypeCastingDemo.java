package demo;

public class TypeCastingDemo {
	public static void main(String[] args) {
		int number = 10;
		float f = number; //widening /implicit //int to float
		number = (int)f; //narrowing / explicit//float to int
		short s = (short)number; //narrowing / explicit//int to short
		number = s; //widening /implicit //short to int
		double d = f; //widening /implicit // float to double
		d = number; //widening /implicit //int to double
		long l = number; //widening /implicit //int to long
		byte b = (byte)number;//narrowing / explicit//int to byte
		s = b;//widening /implicit // byte to short
		number = (int)l; //narrowing / explicit //long to int
		number = (int)d; //narrowing / explicit double to int
		s = (short)f; //widening /implicit  float to short
		l = (long)f;//narrowing / explicit //float to long
		char ch = 'a';
		number = ch;//widening /implicit //char to int
		s = (short)ch;//widening /implicit//char to short
		l = ch;//widening /implicit  //char to long
		
	}

}
