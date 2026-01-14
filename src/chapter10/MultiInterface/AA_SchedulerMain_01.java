package chapter10.MultiInterface;

import java.util.Scanner;

public class AA_SchedulerMain_01 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.println();
			System.out.println("R or r : 한명씩 차례로 할당");
			System.out.println("L or l : 쉬고 있거나 대기가 가장 적은 상담원에게 할당");
			System.out.println("P or p : 업무 skill 값이 높은 상담원에게 할당");
			System.out.println("S or s : 종료");
			System.out.print("전화 상담 방식을 선택하세요 : ");
			
			
//			char input = scan.next().toUpperCase().charAt(0);
			char input = scan.next().charAt(0);
			input = Character.toUpperCase(input);
			
			if(input == 'R') {
				run(new AA_RoundRobin());
			}else if(input == 'L') {
				run(new AA_LeastJob());
			}else if(input == 'P') {
				run(new AA_PriorityAllocation());
			}else if(input == 'S') {
				System.out.println("시스템 종료");
				break;
			}else {
				System.out.println("지원 불가 서비스. 다시 입력");
			}
		}
		
		
	}
	
	public static void run(AA_Scheduler s) {
		s.getNextCall();
		s.sendCallToAgent();
	}
	
}
