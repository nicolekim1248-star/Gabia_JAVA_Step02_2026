package chapter15.hashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class AC_MapDifference_03 {

	public static void main(String[] args) {


		Map<String, String> hashMap = new HashMap<>();

		hashMap.put("apple", "red");
		hashMap.put("banana", "yellow");
		hashMap.put("grape", "purple");
		hashMap.put("orange", "orange");

		//HashMap 출력(순서 X, 무작위)
		System.out.println("-------HashMap 출력(순서 X, 무작위)---------");
		for(Map.Entry<String, String> entry:hashMap.entrySet()) {
			System.out.println(entry.getKey()+": "+entry.getValue());
		}

		System.out.println();
		
		
		
		//HashMap 객체 생성 및 데이터 추가
		Map<String, String> LinkedhashMap = new LinkedHashMap<>();
		LinkedhashMap.put("apple", "red");
		LinkedhashMap.put("banana", "yellow");
		LinkedhashMap.put("grape", "purple");
		LinkedhashMap.put("orange", "orange");
		
		//HashMap 출력(순서 O)
		System.out.println("-------HashMap 출력(순서 O)---------");
		
		for(Map.Entry<String, String> entry:LinkedhashMap.entrySet()) {
			System.out.println(entry.getKey()+": "+entry.getValue());
		}

	}

}
