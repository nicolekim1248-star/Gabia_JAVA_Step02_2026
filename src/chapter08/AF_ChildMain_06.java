package chapter08;

public class AF_ChildMain_06 {

	public static void main(String[] args) {

		AF_Child child = new AF_Child();
		
		child.method1(); //부모꺼
		child.method2(); //자식꺼
		child.method3(); //자식꺼
		System.out.println();
		
		AF_Parent parent1 = child;
		parent1.method1(); //부모꺼
		parent1.method2(); //자식꺼
		System.out.println();
		
		
		AF_Parent parent2 = new AF_Parent();
		parent2.method1(); //부모꺼
		parent2.method2(); //부모꺼
		
	}

}
