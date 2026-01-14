package chapter08;

public class AI_Employee {

	String name;
	int salary;
	
	public AI_Employee(String name, int salary) {
		this.name = name;
		this.salary = salary;
	}
	
	public void work() {
		System.out.println(name+" "
				+ "직원 근무중.");
	}
//	public void work(String s) {}
	
	public void getInfo() {
		System.out.println("이름: "+name+", 연봉: "+salary+"만원");
	}
}
