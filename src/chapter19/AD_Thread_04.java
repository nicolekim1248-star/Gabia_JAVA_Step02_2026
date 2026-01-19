package chapter19;

class Counter{
	
	private int count =0;
	
	//synchronized: 공유 자원에 대해 한번에 하나의 스레드만 접근하게 함
	synchronized void increment()	{
		count++;
	}
	
	public int getCount() {
		return count;
	}
}

public class AD_Thread_04 {

	public static void main(String[] args) {

		Counter counter = new Counter();
		
		Runnable task=() -> {
			for(int i=0; i<1000;i++) {
				counter.increment();
				
			}
			System.out.println(counter.getCount());
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		//동시실행 되어도 충돌이 없음
		t1.start();
		t2.start();
		
		try {
			t1.join();// t1이 끝날때까지 기다림
			t1.join();
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
	}

}
