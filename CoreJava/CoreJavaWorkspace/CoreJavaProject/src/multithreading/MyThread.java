package multithreading;

public class MyThread extends Thread {
public MyThread() {
	
}
public MyThread(String name) {
	super(name);
}
	public void run() {
		for(int i = 1; i<11;i++) {
			System.out.println(getName()+" : "+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
