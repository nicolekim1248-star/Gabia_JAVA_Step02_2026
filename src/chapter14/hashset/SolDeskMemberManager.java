package chapter14.hashset;

import java.util.*;

public class SolDeskMemberManager {
	
	//HashSet 공간을 이용해서 멤버정보를 관리
	private Set<SolDeskMember> members;
	
	//생성자를 통해 객체의 메모리 확보
	public SolDeskMemberManager() {
		members = new HashSet<SolDeskMember>();
	}
	
	
	public void addMember(SolDeskMember member) {
		if(members.add(member)) {
			System.out.println(member.getMemberName()+"님 회원가입 성공!");
		}else {
			System.out.println(member.getMemberName()+"는(은) 이미 존재하는 아이디");
		}
	}//addMember
	
	public void showAllMember() {
		for(SolDeskMember member: members) {
			System.out.println(member);
		}
		
	}//showAllMember
	
}
