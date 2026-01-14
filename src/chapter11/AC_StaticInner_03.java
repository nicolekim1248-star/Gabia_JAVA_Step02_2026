package chapter11;




public class AC_StaticInner_03 {
	//필드
	int a = 10; //stack 영역
	private int b=100; //Class 내부에서만 사용가능
	static int c=200; //Metaspace 영역
	
	//생성자
	
	//메서드
	
	//내부 클래스 => Metaspace
	static class Inner{
		//필드
		static int d = 1000;
		
		public void printData() {
//			System.out.println("Metaspace 영역이 아니므로 사용 불가: "+ a);
//			System.out.println("Metaspace 영역이 아니므로 사용 불가: "+ b);
			System.out.println("Metaspace 영역이므로 사용 가능: "+ c);
			System.out.println("Metaspace 영역이므로 사용 가능: "+ d);
			
		}
	}
	public static void main(String[] args) {
		
		Inner inner = new Inner();
		inner.printData();
		
	}
	
}
