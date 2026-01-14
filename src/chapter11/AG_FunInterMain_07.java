package chapter11;

public class AG_FunInterMain_07 {

	public void test()	{
		new AG_FunInter() {
			
			@Override
			public void printData() {
				System.out.println("오늘은 목요일 추어용!");
			}//printData
			
		}.printData(); //객체명 대신 메서드 호출
	}//test
	public static void main(String[] args) {
		AG_FunInterMain_07 funinter = new AG_FunInterMain_07();
		funinter.test();
		
		
	}

}
