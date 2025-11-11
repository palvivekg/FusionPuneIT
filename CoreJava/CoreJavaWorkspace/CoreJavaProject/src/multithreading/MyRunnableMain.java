package multithreading;

public class MyRunnableMain {
public static void main(String[] args) {
	
	MyRunnableThread obj = new MyRunnableThread();
	Thread thread1 = new Thread(obj);
	thread1.setName("MyRunnableThread-1");
	
	thread1.start();
	
	Thread thread2 = new Thread(obj,"MyRunnableThread-2");
	thread2.start();

	Thread t = Thread.currentThread();
	for(int i = 1; i<=10;i++) {
		System.out.println(t.getName()+":"+i);
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	}
	try {
		thread1.join();
		thread2.join();
	} catch (InterruptedException e) {
		
		e.printStackTrace();
	}
	System.out.println("End of main !!");
}
}
