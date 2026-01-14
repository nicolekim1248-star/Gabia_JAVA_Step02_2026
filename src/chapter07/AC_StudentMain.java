package chapter07;

public class AC_StudentMain {

	public static void main(String[] args) {
		// studentLee에 이수정으로 설정후 serialNum과 StudentName 출력
		AC_Student03 studentLee=new AC_Student03();
		
		studentLee.setStudentName("이수정");
		System.out.println("이름: "+studentLee.getStudentName()+
				" | 학번: "+studentLee.getSerialNum());
		System.out.println(studentLee.studentID);
		
		AC_Student03 studentKim=new AC_Student03();

		studentKim.setStudentName("김우성");
		System.out.println("이름: "+studentKim.getStudentName()+
				" | 학번: "+studentKim.studentID);
		System.out.println(studentKim.studentID);
		
		AC_Student03 studentPark=new AC_Student03();

		studentPark.setStudentName("박정우");
		System.out.println("이름: "+studentPark.getStudentName()+
				" | 학번: "+studentPark.studentID);
		System.out.println(studentPark.studentID);
		
		
	}

}
