package chapter19;

public class AG_Thraed_Runnable_08 implements Runnable {

	public static void main(String[] args) {

		//일반 실행
		System.out.println("메인 메서드 시작");
		AG_Thraed_Runnable_08 t1 = new AG_Thraed_Runnable_08();
		Thread mThread = new Thread(t1);
		mThread.start();
		try {
			
			mThread.join(); //줄세우기 주소와 주소 맞물리기
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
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
