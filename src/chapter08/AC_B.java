package chapter08;

public class AC_B {

	public void method() {
		AC_A_03 a=new AC_A_03();
		a.field="value";
		a.method();
	}
	public static void main(String[] args) {
		AC_B b = new AC_B();
		b.method();
		
	}
	
}
