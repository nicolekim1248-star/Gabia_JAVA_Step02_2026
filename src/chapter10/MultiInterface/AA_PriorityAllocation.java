package chapter10.MultiInterface;

public class AA_PriorityAllocation implements AA_Scheduler{
	
	@Override
	public void getNextCall() {
		System.out.println("고객 등급이 높은 순서대로 대기열에서 가져옵니다.");
	}

	@Override
	public void sendCallToAgent() {
		System.out.println("업무 skill 값이 가장 높은 상담원에게 먼저 배분합니다.");
	}
}
