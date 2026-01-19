package chapter18.stream;

import java.util.*;
import java.util.stream.*;


public class AE_StudentStreamOperationMain_05 {

	public static void main(String[] args) {
		
		AE_Student[] stuArr = { new AE_Student(1, "홍길동", 85), new AE_Student(2, "이범석", 77), new AE_Student(3, "김홍석", 84),
				new AE_Student(4, "최민호", 56), new AE_Student(5, "김수정", 66), new AE_Student(6, "최혜진", 79) };

		//학생 이름만 추출후 리스트에 저저아
		List<String> names = Stream.of(stuArr) //스트림변환
				.map(AE_Student::getName) //이름만 추출
				.collect(Collectors.toList());
		
		System.out.println(names);
		
		//영어 점수만 가져오기
		List<Integer> Escore = Stream.of(stuArr)
				.map(AE_Student::getEng)
				.collect(Collectors.toList());
		
		System.out.println(Escore);
		
		//영어 점수가 70점 이상인 학생의 이름만 가져오기
		List<String> Escoreover = Stream.of(stuArr)
				.filter(s -> s.getEng()>=70) //영어 점수가 70점 이상인 학생
				.map(AE_Student::getName)				
				.collect(Collectors.toList());
		
		System.out.println(Escoreover);
		
		
	}

}
