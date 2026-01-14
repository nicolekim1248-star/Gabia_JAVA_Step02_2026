package chapter14.treeSet;

import java.util.*;
public class AC_ComparableStudentMain_03 {

	public static void main(String[] args) {
	
		//students
		List<AC_Student> students = new ArrayList<AC_Student>();
		
		
		students.add(new AC_Student("Bob", 85));
		students.add(new AC_Student("Charlie", 80));
		students.add(new AC_Student("Alice", 85));
		
		//Comparable을 사용한 정렬 메서드
		Collections.sort(students); 
	
		for(AC_Student student: students) {
			System.out.println(student);
		}
		
		
		
	}

}
