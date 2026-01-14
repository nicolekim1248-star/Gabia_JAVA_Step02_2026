package chapter08;

public class AD_Student extends AD_People{

	public int studentNo;

	public AD_Student(String name, String phone, int studentNo) {
		super(name, phone);
		this.studentNo = studentNo;
	}
	
	public void getInfo()	{
		System.out.println(name);
		System.out.println(phone);
		System.out.println(studentNo);
	}

	
	
}
