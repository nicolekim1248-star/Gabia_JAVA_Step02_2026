package chapter14.hashset;

import java.util.*;
public class SolDeskMemberMain_03 {

	public static void main(String[] args) {
		
		//SolDeskMember의 객체(멤버)가 저장될 수 있는 HashSet이 생성됨
		SolDeskMemberManager manager = new SolDeskMemberManager();
		
		//회원가입시 필요한 정보 저장
		SolDeskMember member1 = new SolDeskMember(1001, "김자바");
		SolDeskMember member2 = new SolDeskMember(1002, "이자바");
		SolDeskMember member3 = new SolDeskMember(1003, "박자바");
//		SolDeskMember member4 = new SolDeskMember(1004, "최자바");
	
		manager.addMember(member1);
		manager.addMember(member2);
		manager.addMember(member3);
		manager.addMember(new SolDeskMember(1004, "최자바"));
		
		
		manager.showAllMember();
		
		manager.addMember(new SolDeskMember(1003, "박자바")); //중복 아이디 넣을때
		
		//전체회원 목록
		System.out.println("---------------------");
		manager.showAllMember();
		
	}
}
