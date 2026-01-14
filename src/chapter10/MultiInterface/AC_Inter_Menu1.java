package chapter10.MultiInterface;

public interface AC_Inter_Menu1 {
	
	abstract String jajang();
	
	String jjambbong();
	
	default void show() {
		System.out.println("중식 맛집!");
	}
	
	
}
