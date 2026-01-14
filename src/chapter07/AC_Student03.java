package chapter07;

public class AC_Student03 {

	private static int serialNum = 10000;
	int studentID;
	String StudentName;
	int grade;
	String address;

	public AC_Student03() {
		serialNum++;
		this.studentID = serialNum;
	}

	public String getStudentName() {
		return StudentName;
	}

	public void setStudentName(String studentName) {
		StudentName = studentName;
	}

	public static int getSerialNum() {
		return serialNum;
	}

}
