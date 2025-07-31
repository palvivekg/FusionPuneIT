package demo;

public class BlockDemo {
	private int number;
	private static int count;
	{
		number = 10;
		count = 100;
		System.out.println("Initialization(init) Block !!!");
	}

	public BlockDemo() {
		System.out.println("BlockDemo Default Constructor !!!");
		number = 20;
	}

	static {
		// within static block can't acces non-static properties
		// number = 10;
		count = 200;
		System.out.println("Static Block !!!");
	}

	public BlockDemo(int number) {
		super();
		this.number = number;
		System.out.println("Block Demo Parameterized construtor !!!");
		
	}

	public static void main(String[] args) {
		System.out.println("Count is :" + count);// 200
		BlockDemo obj = new BlockDemo();
		System.out.println("Number is :" + obj.number);// 20
		System.out.println("Count is :" + count);// 100
		obj = new BlockDemo(30);
		System.out.println("Number is :" + obj.number);//30
		System.out.println("Count is :" + count);//100
	}
}

//hcontok WErhjd0
