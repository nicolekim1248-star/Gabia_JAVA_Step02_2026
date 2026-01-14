package chapter15.hashmap;

public class AF_MemberHashMapMain_06 {

	public static void main(String[] args) {
		
		AF_MemberHashMap memberHashMap = new AF_MemberHashMap();

		memberHashMap.addMember(new AF_Member(1001, "이수정"));
		memberHashMap.addMember(new AF_Member(1002, "박진영"));
		memberHashMap.addMember(new AF_Member(1003, "김우진"));

		AF_Member memberJung = new AF_Member(1004, "정하나");
		memberHashMap.addMember(memberJung);

		memberHashMap.showAllMember();

		memberHashMap.removeMember(1002);
		// 중복이 안됨
		memberHashMap.addMember(new AF_Member(1003, "김우진"));
		memberHashMap.showAllMember();
	}

}
