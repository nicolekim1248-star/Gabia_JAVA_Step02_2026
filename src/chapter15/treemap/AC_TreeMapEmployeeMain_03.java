package chapter15.treemap;

import java.util.Map;
import java.util.TreeMap;
public class AC_TreeMapEmployeeMain_03 {

	public static void main(String[] args) {

		TreeMap<Integer, AC_Employee> employeeMap = new TreeMap<Integer, AC_Employee>();

		employeeMap.put(1002, new AC_Employee("나사원",30));
		employeeMap.put(1001, new AC_Employee("이사원",35));
		employeeMap.put(1003, new AC_Employee("김사원",28));
		employeeMap.put(1005, new AC_Employee("박사원",40));
		employeeMap.put(1004, new AC_Employee("최사원",39));

		for(Map.Entry<Integer, AC_Employee> entry : employeeMap.entrySet()){
			System.out.println(entry.getKey()+": "+entry.getValue());

		}

		//특정학생 조회
		int employeeId=1004;
		System.out.println("\n"+employeeId+"번 사원의 정보: "+employeeMap.get(employeeId));

	}

}
