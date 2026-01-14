package chapter14.treeSet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AD_ComparatorEmployeeMain_03 {

	public static void main(String[] args) {

		//employees
		List<AD_Employee> employees = new ArrayList<AD_Employee>();

		employees.add(new AD_Employee("Alice", 20));
		employees.add(new AD_Employee("Daniel", 35));
		employees.add(new AD_Employee("Bob", 31));
		employees.add(new AD_Employee("Charlie", 28));

		System.out.println("이름을 기준으로 오름차순 정렬");
		Collections.sort(employees, new AD_NameComparator());

		for(AD_Employee employee: employees) {
			System.out.println(employee); //String = e1.name().compareToIgnoreCase(e2.name());
		}

		System.out.println();
		
		System.out.println("나이를 기준으로 오름차순 정렬");
		Collections.sort(employees, new AD_AgeComparator());

		for(AD_Employee employee: employees) {
			System.out.println(employee); //int = Integer.compare(e1.age(), e2.age());
		}

	}

}

