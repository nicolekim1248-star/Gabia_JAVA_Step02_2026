package chapter18.stream;

import java.util.*;

public class AA_StreamMain_01 {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Ann", "Lee", "go", "seo", "ga"); //asList: List 만들기
		
		//길이가 3이상인 이름을 대문자로 바꾸고 정렬하여 출력.(문법을 외워용~)
		names.stream()
			.filter(name -> name.length() >=3).map(String::toUpperCase).sorted()
			.forEach(System.out::println);
		
		//---------------------------------------------------
		int arr[] = { 39, 58, 88, 56, 77, 99, 23 };
		
		//오름차순 정렬 후 출력
		System.out.println("오름차순 정렬 후 출력");
		Arrays.stream(arr).sorted().forEach(System.out::println);
		
		//짝수 출력
		System.out.println("짝수 출력");
		Arrays.stream(arr).sorted().filter(n -> n%2 == 0 ).forEach(System.out::println);
		
		//배수(filter()) &&
		System.out.println();
		System.out.println("2의 배수도 아니고, 3의 배수도아닌 숫자 출력");
		Arrays.stream(arr)
			.sorted().filter(n -> n%2 != 0).filter(n -> n%3 != 0)
			.forEach(System.out::println);
	}
}
