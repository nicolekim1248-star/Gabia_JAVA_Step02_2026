package chapter08;

public class AC_C extends AC_A_03{
	
	public AC_C() {
		super(); // A클래스에 생성자가
		this.field="value";
		this.method();
	}
	
	public static void main(String[] args) {
		AC_C c = new AC_C();
		c.method();
		
	}
}
