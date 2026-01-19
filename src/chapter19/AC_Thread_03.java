package chapter19;

class MyThread extends Thread{
	
	@Override
	public void run() {
		for(int i=0; i<5; i++) {
			System.out.println("Thread"+Thread.currentThread().getName()+": "+i);
			try {
				Thread.sleep(500); //0.5초
			} catch (Exception e) {
				e.printStackTrace();
			}//try
			
		}//for
	}
	
}//MyThread



public class AC_Thread_03 {
	
	public static void main(String[] args) {
		
		MyThread mt1 = new MyThread();
		MyThread mt2 = new MyThread();
		mt1.start(); // Thread.currentThread().getName() => Thread-0
		mt2.start(); // Thread.currentThread().getName() => Thread-1
	}

}
