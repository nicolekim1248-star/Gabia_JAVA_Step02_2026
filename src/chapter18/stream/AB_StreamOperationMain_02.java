package chapter18.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class AB_StreamOperationMain_02 {

	public static void main(String[] args) {

		List<String> list = Arrays.asList("Sophia", "Emma", "Olivia", "Isabella", "Mia");
		
		Stream<String> stream = list.stream();
		
		stream.sorted().forEach(System.out::println);
		//에러: 사용한 스트림은 재사용이 안됨
		//중간연산 sorted() 수행 후 최종연산 foreach()
//		stream.filter(s -> s.contains("m")).forEach(System.out::println);

		System.out.println();
		System.out.println("m or M 이 들어간 이름 출력");
		list.stream().filter(s -> s.toUpperCase().contains("M"))
			.forEach(System.out::println);;
		
		System.out.println();
		System.out.println("이름 길이가 5자 이상인 이름 출력");
		list.stream().filter(k -> k.length() >= 5)
			.forEach(System.out::println);
		
		
		
	}

}
