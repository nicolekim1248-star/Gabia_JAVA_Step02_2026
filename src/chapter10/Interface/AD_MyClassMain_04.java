package chapter10.Interface;

public class AD_MyClassMain_04 {
	public static void main(String[] args) {
		
		AD_MyClass mClass = new AD_MyClass();
		
		mClass.x();
		mClass.y();
		mClass.myMethod();
		System.out.println("-----------");
		
		//x 클래스 타입
		AD_X x1 = new AD_MyClass();
		x1.x();
//		x1.y();
//		x1.myMethod();
		
		System.out.println("-----------");
		//y 클래스 타입
		AD_Y y1 = new AD_MyClass();
//		y1.x();
		y1.y();
//		y1.myMethod();
		
		System.out.println("-----------");
		
		//MyInterface 클래스 타입
		AD_MyInterface mi = new AD_MyClass();
		mi.x();
		mi.y();
		mi.myMethod();
		
	}
}
