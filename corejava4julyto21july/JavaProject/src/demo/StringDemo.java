package demo;

public class StringDemo {
	static public void main(){
	System.out.println("My main method ");	
	}
	
	public static void main(String[] args) {
		//main
		String s1 = new String("Hello");
		System.out.println("s1 :"+s1);
		
		char ch = s1.charAt(2);
		System.out.println("Character at 2nd Index : "+ch);
		
		String s2 = new String("Hi");
		System.out.println("s2 :"+s2);
		int i = s1.compareTo(s2);
	   	System.out.println("s1 compareTo s2 :"+i);
	   	
	   	String s3 = new String("hello");
	   	System.out.println("s3 :"+s3);
	   	i = s1.compareTo(s3);
	   	System.out.println("s1 CompareTo s3 :"+i);
	   	i = s1.compareToIgnoreCase(s3);
	   	System.out.println("s1 CompareToIgnorecase :"+i);
	   	
	   	String s4 = s1.concat(s2);
	   	System.out.println("After s4 =s1.concat(s2) s1 :"+s1);//Hello
	   	System.out.println("s4 :"+s4);//HelloHi
	   	
	   	s4 = s1+s2+s3;
	   	System.out.println("After s4 = s1+s2+s3 : s1 :"+s1);
		System.out.println("After s4 = s1+s2+s3 : s2 :"+s2);
		System.out.println("After s4 = s1+s2+s3 : s3 :"+s3);
		System.out.println("After s4 = s1+s2+s3 : s4 :"+s4);
		
		System.out.println("s1.equals(s3) : "+(s1.equals(s3)));
		System.out.println("s1.equalsIgnoreCase(s3) :"+(s1.equalsIgnoreCase(s3)));
		
		String s5 = "Hello";
		System.out.println("s5 :"+s5);
		System.out.println("s1.equals(s5) :"+(s1.equals(s5)));
		System.out.println("s1==s5 :"+(s1==s5));
		
		String s6 = "Hello";
		System.out.println("s6 :"+s6);
		System.out.println("s6.equals(s5) :"+(s6.equals(s5)));
		System.out.println("s6==s5 :"+(s6==s5));
		
		String s7 = 10+20+30+s1+40+50;
		System.out.println("s7 :"+s7);
		s7 = 10+20+30+s1+(40+50);
		System.out.println("s7 :"+s7);
		s7 = 10+20+s1+30+s1+(40+50);
		System.out.println("s7 :"+s7);
		s7 = s2+10+20+s1+30+s1+40+50;
		System.out.println("s7 :"+s7);
		int index = s7.indexOf("Hello");
		System.out.println("indexof Hello "+index);//6 
		index = s7.lastIndexOf("Hello");
		System.out.println("Last Index Of Hello "+index);//13
		
		
		
		
		
	}

}
