package chapter19;

public class AA_Thread_01 extends Thread{
	
	@Override
	public void run() {
		// 프로젝트가 독립적으로 실행
		for(int i=0; i<10; i++) {
			System.out.println((i+1)+"번째 스레드 실행");
		}
	}

}
