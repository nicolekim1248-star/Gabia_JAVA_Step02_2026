package chapter08;

public class AI_CompanyMain_09 {

	public static void main(String[] args) {
		// Employee 객체 생성후 메서드 사용
		
		AI_Employee employee1 = new AI_Employee("나물", 6000);
		employee1.work();
		employee1.getInfo();
		System.out.println("---------------------------");
		
		// Manager 객체 생성후 메서드 사용
		AI_Manager manager1 = new  AI_Manager("나림", 7000, "마케팅부");
		manager1.work();
		manager1.approveLeave(employee1.name);
		manager1.getInfo();
		System.out.println("---------------------------");
		
		// 상속개념이 보이게 객체 생성후 메서드 사용
		AI_Employee manager2 = new AI_Manager("나경", 8000, "인사팀");
		manager2.work();
		manager2.getInfo();
//		manager2.approveLeave(employee1.name); //err: Manager에 설명해둠
		/*컴파일 에러
		/*교집합만 들어올 수 있음 -> 객체의 주체: Employee타입으로 간주하여 Manager 고유 기능은 사용 X */
		
		manager1.approveLeave(manager2.name);
	}

}
