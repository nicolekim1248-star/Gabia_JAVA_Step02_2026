package chapter14.treeSet;

import java.util.Set;
import java.util.TreeSet;

public class AA_TreeSetMain_01 {

	public static void main(String[] args) {

		Set<String> treeSet = new TreeSet<String>();

		//요소추가
		treeSet.add("Orange");
		treeSet.add("Banana");
		treeSet.add("Apple");

		//중복 X
		treeSet.add("Apple");

		System.out.println("treeSet: " + treeSet);

		if (treeSet.contains("Banana")) {
			System.out.println("Banana is in the treeSet");
		}

		// 요소 삭제
		treeSet.remove("Orange");
		System.out.println("After remove: " + treeSet);
	}

}
