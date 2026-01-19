package chapter19;

public class AB_ThreadMain_02 {
	
	public static void main(String[] args) {
		AB_Thread_02 t1 = new AB_Thread_02(); //0~9까지의 요소가 temp 배열방에 생성
		t1.start(); // Thread1: 소요시간 10초
		
		
		
		//Thread2
		try {
			Thread.sleep(11000); //11s
			System.out.println("시스템 종료");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
