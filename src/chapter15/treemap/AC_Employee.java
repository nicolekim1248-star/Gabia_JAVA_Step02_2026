package chapter15.treemap;

public class AC_Employee {
	
	String name;
	int age;

	public AC_Employee(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return name + "님 " + age+"세";
	}
	
	
	
}
