package chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class AF_MemberHashMap {

	private HashMap<Integer, String> hashMap ;
	
	
	public AF_MemberHashMap() {
		hashMap = new HashMap<Integer, String>();
	}

	public void addMember(AF_Member m) {
//		hashMap.putIfAbsent(m.memberId(), m.memberName()); //있으면 안들어가고, 없으며 들어감
		if(hashMap.containsKey(m.memberId())) {
			System.out.println("아이디 존재함");
		}else {
			hashMap.put(m.memberId(), m.memberName());
		}
	}
	
	public void removeMember(int i) {
		if(hashMap.containsKey(i)) {
			System.out.println(hashMap.get(i)+" 삭제 완료");
			hashMap.remove(i);
		}else {
			System.out.println("아이디 없음");
		}
		
	}
	
	
	public void showAllMember() {
		for(Entry<Integer, String> entry:hashMap.entrySet()) {
			System.out.println(entry.getKey()+": "+entry.getValue());
		}
		
//------ Interator 쓰기 --------------------------------------------------------------------------
//		Iterator<Integer> ir = hashMap.keySet().iterator();
//		
//		while(ir.hasNext()) {
//			int key = ir.next();
//			String member=hashMap.get(key);
//			System.out.println(member);
//		}
	}
}
