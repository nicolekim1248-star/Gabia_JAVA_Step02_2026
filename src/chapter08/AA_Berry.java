package chapter08;



//상속키워드: extends
public class AA_Berry extends AA_Fruit {

	
	private String name; 
	private String size; 

	
	//초기화 메서드
	public void Set2(String a, String b) {
		name =a;
		size =b;
	}
	

	public void Disp2() {
		System.out.println("과일 이름: "+name);
		System.out.println("사이즈: "+size);
	}







}
