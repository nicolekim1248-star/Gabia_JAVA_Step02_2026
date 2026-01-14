package chapter08;

public class AI_Manager extends AI_Employee{

	String department;

	public AI_Manager(String name, int salary, String department) {
		super(name, salary);
		this.department = department;
	}

	@Override
	public void work() {
		System.out.println(name+" 팀장이 "+department+" 부서 관리중");
	}
	
//	@Override
//	public void work(String name) {
//		approveLeave(name);
//	}
	
	// 나가서 자식이 혼자 저지른일 (부모는 모름)
	public void approveLeave(String employeeName) {
		System.out.println(name+" 팀장이 "+employeeName+" 의 휴가를 승인");
		
	}
	
	
}
