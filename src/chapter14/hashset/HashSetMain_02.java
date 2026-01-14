package chapter14.hashset;

import java.util.*;
public class HashSetMain_02 {

	public static void main(String[] args) {
		
		Set<String> hashSet = new HashSet<String>();
		
		//요소추가
		hashSet.add("Apple");
		hashSet.add("Banana");
		hashSet.add("Orange");
		
		hashSet.add("Apple");
		
		System.out.println("HashSet: "+hashSet);
		
		if(hashSet.contains("Banana")) {
			System.out.println("바나나 있음");
		}else {
			System.out.println("바나나 없음");
		}
		
		//요소 삭제
		hashSet.remove("Orange");
		System.out.println("HashSet: "+hashSet);
	}

}
