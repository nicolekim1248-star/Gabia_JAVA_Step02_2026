package chapter19;

public class AH_DemondThread_09 implements Runnable{

	static boolean autoSave = false;;

	public static void main(String[] args) {

		AH_DemondThread_09 dm = new AH_DemondThread_09(); //일반객체
		Thread t = new Thread(dm); //일반 객체를 스레드로 변활 -> run()을 start()로 변경
		t.setDaemon(true); //데본 스래드로 변환(메인이 종료되면 자동종료)
		t.start();//데몬 스레드 실행
		
		for(int i=0;i<15; i++) {
			//메인 스레드
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.out.println(i);//메인
			if(i==3)
				autoSave=true;
			
		}
		
		
	}





	@Override
	public void run() {
		while(true){
			try {
				Thread.sleep(3000);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			if(autoSave)
				System.out.println("자동 저장 중");
		}
		
	
	}


}
