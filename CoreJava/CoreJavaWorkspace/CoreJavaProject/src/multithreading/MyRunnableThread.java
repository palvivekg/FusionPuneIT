package multithreading;

public class MyRunnableThread implements Runnable{

	@Override
	public void run() {
		Thread t  = Thread.currentThread();
		for(int i = 1; i<11;i++) {
			System.out.println(t.getName()+" :"+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			
			
		}
		
	}

	
}
