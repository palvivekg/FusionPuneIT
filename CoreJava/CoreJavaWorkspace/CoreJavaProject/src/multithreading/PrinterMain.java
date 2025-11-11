package multithreading;

public class PrinterMain {
public static void main(String[] args) {
	
	Printer printer = new Printer();
	PrinterThread t1 = new PrinterThread("Hii", printer);
	PrinterThread t2 = new PrinterThread("Hello", printer);
	PrinterThread t3 = new PrinterThread("Welcome", printer);
	
	Thread thread1 = new Thread(t1);
	Thread thread2 = new Thread(t2);
	Thread thread3 = new Thread(t3);
	
	
	thread1.start();
	thread2.start();
	thread3.start();
	
	try {
		thread1.join();
		thread2.join();
		thread3.join();
	} catch (InterruptedException e) {
		
		e.printStackTrace();
	}
	
}
}
