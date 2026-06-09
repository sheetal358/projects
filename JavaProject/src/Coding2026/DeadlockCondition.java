package Coding2026;

public class DeadlockCondition {

	static final Object lock1 = new Object();
	static final Object lock2 = new Object();
	
	public static void main(String[] args) {
		Thread t1 = new Thread(()->{
			synchronized(lock1) {
			
			System.out.println("thread 1 holding lock1");
			
			try {
				Thread.sleep(2000);
				}
			catch(Exception e) {}
			
			synchronized(lock2) {
			
			System.out.println(" thread 1 holding lock2");
			}
			}
			
		});
		
		Thread t2 = new Thread(()->{
			synchronized(lock2) {
			
			System.out.println("thread 2 holding lock2");
			
			try {
				Thread.sleep(2000);
				}
			catch(Exception e) {}
			
			synchronized(lock1) {
			
			System.out.println(" thread 2 holding lock1");
			}
			}
			
		});
		
		
		

	}

}
