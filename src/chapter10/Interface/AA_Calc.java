package chapter10.Interface;

public interface AA_Calc { //interface는 public 못씀 메소드 한정 //추상메소드는 노상관

	//멤버변수 
	public static final double PI = 3.14;
	int ERROR = -999999;
	
	int add(int num1, int num2);
	int sub(int num1, int num2);
	int tim(int num1, int num2);
	int div(int num1, int num2);
	
	//일반 메서드 사용 불가능
//	public void display(){ }
	
	default void description() {
		System.out.println("정수 계산기");
	}
	
	static int total(int[] arr) {
		int total =0;
		
		for(int i:arr) {
			total += i;
		}
		
//		myMethod();//private은 같은 static이 아니면 메모리 공간이 달라서 안됨
		mystaticMethod();
		return total;
	}
	
	private void myMethod() {
		System.out.println("private 메서드");
	}
	//정적 메서드 -> 객체 생성 과정 상관없이 클래스명으로 사용 가능
	private static void mystaticMethod() {
		System.out.println("private 메서드");
	}
	
}
