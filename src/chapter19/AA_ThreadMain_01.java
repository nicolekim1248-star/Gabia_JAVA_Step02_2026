package chapter19;

public class AA_ThreadMain_01 {
	
	public static void main(String[] args) {
		
		AA_Thread_01 t = new AA_Thread_01();
		
//		t.run(); //독립적 공간은 있지만 스레드 역할은 못함
		t.start(); //동시적 실행
		
//		System.err.println("err");
//		System.out.println("out");
		
		System.out.println("main 종료");


	}

}
