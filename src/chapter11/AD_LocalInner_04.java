package chapter11;

class Outter{
	
	//외부 클래스 멤버 변수
	int outNum = 1000;
	static int sNum = 2000;
	
	//Class(X) 익명의 클래스
	Runnable getRunnable(int i) {//int i final
		
		int num = 100;//final
		
		class MyRunnable implements Runnable{ 

			int localNum = 10; //맴버변수
			
			@Override
			public void run() {
//				num=200; //재정의가 암됨 -> final
//				i = 100; //재정의가 암됨 -> final
				
				System.out.println("num: "+num);
				System.out.println("localNum: "+localNum);
				System.out.println("(외부)outNum: "+outNum);
				
				System.out.println("(외부 Metaspace)sNum: "+ Outter.sNum);
				
			}
			
		}//MyRunnable
		
		return new MyRunnable();

	}//getRunnable
}

public class AD_LocalInner_04 {
	public static void main(String[] args) {
		Outter out = new Outter();
		Runnable runner =out.getRunnable(10);
		runner.run();
	}

}
