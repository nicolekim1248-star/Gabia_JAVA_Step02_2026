package chapter10.Interface;

public class AD_MyClass implements AD_MyInterface, AD_X, AD_Y{

	@Override
	public void x() {
		System.out.println("x()");
	}

	@Override
	public void y() {
		System.out.println("y()");		
	}

	@Override
	public void myMethod() {
		System.out.println("myMethod()");
	}
	
}
