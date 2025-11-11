package multithreading;

public class MyThreadMain {

	public static void main(String[] args) {
		//New Born State
		MyThread thread1 = new MyThread();
		thread1.setName("MyThread-1");
		
		//Ready to run / runnable state
		thread1.start(); // Thread class method : start()
		MyThread thread2 = new MyThread("MyThread-2");
		thread2.start();
		
		//thread1.start(); //IllegalThreadStateException
		
		//To get currently running thread object
		Thread t  = Thread.currentThread();
		
		for(int i =1; i<=10; i++) {
			System.out.println(t.getName()+" : "+i);
			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				thread1.join();
				thread2.join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		//diffrent diffrent output because totaly depends on processar
		System.out.println("End of main() !!!");
		
		
		
	}

	private static String getName() {
		// TODO Auto-generated method stub
		return null;
	}
}
