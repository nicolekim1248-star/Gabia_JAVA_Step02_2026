package chapter19;

public class AF_Thraed_Runnable_07 implements Runnable {

	public static void main(String[] args) {

		//일반 실행
		System.out.println("메인 메서드 시작");
		AF_Thraed_Runnable_07 t1 = new AF_Thraed_Runnable_07();
		t1.run();
		System.out.println("=============================");
		
		Thread mThread = new Thread(t1);
		mThread.start();
		System.out.println("메인 스래드 종료");
		
	}//main

	@Override
	public void run() {
		System.out.println("run() 메서드 실행");
		first();
	}
	
	private void first() {
		System.out.println("first() 메서드 실행");
		second();
	}
	
	private void second() {
		System.out.println("second() 메서드 실행");
	}
	
	
	
}
