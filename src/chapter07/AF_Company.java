package chapter07;

public class AF_Company {

	private static AF_Company instance= new AF_Company();
	
	public AF_Company() {
		// TODO Auto-generated constructor stub
	}
	
	public static AF_Company getInstance() {
		
		// 예외처리 -> 생성됨 객체가 없으면 객체 생성
		if(instance ==null) {
			instance = new AF_Company();
		}
		
		return instance;
		
	}
	
	
}
