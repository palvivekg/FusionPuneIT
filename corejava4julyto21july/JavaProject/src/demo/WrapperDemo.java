package demo;

public class WrapperDemo {
	public static void main(String[] args) {
		
		Integer obj1 = new Integer(10);//Boxing:primitive to Wrapper
		System.out.println("obj1 :"+obj1);
		
		Float obj2 = new Float(45.5);//Boxing:Primitive to Wrapper
		System.out.println("obj2 :"+obj2);
		
		//To add 50 into obj1 : Before jdk 1.5
		int a = obj1.intValue();//Unboxing : Wrapper object to primitive
		obj1 = new Integer(a+50);//Boxing : Primitive to Wrapper object
		System.out.println("After adding 50 : obj1 :"+obj1);
		
		//After java 5
		Integer obj3 = 20;//Auto-Boxing 
		System.out.println("obj3 :"+obj3);
		
		//To add 50 into obj1 : After jdk 1.5
		obj2 = obj2+50;//Auto-unboxing and Auto-Boxing
		System.out.println("After adding 50 : obj2 :"+obj2);
		
		obj3+=80;//Auto-unboxing and Auto-Boxing
		System.out.println("After adding 50 : obj3 :"+obj3);
		
		//valueOf() method to do boxing
		Long obj4 = Long.valueOf(50);
		System.out.println("obj4 :"+obj4);
		
		byte b = 20;
		Byte obj5 = Byte.valueOf(b);//orByte obj5 = Byte.valueOf((byte)20);
		System.out.println("obj5 :"+obj5);
		
		short obj6 = Short.valueOf((short)80);
		System.out.println("obj6 :"+obj6);
		
		//Integer obj7 = new Integer("10.5");//NimberFormateException
		Float obj7 = new Float("10.5");
		System.out.println("obj7 :"+obj7);
		Double obj8 = new Double("70.5f");
		System.out.println("obj8 :"+obj8);
		
		//Parse method to convert String to primitive
	  double d = Double.parseDouble("50.5");
	  System.out.println("d : "+d);
		
		long l = Long.parseLong("500");
		System.out.println("l :"+l);
		
		//int number = Integer.parseInt("30.5");//NimberFormateException
		
	}

}
