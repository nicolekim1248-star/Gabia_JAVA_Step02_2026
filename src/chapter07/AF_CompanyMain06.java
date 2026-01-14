package chapter07;

public class AF_CompanyMain06 {

	public static void main(String[] args) {

		//heap
		AF_Company company = new AF_Company();
		AF_Company company2 = new AF_Company();
		
		System.out.println(company);
		System.out.println(company2);
		
		System.out.println("--------singleton--------");
	
		
		
		//MetaSpace 영역에서 객체 생성
		AF_Company mycompany = AF_Company.getInstance();
		AF_Company mycompany2 = AF_Company.getInstance();	
		
		System.out.println(mycompany);
		System.out.println(mycompany2);
		System.out.println(mycompany==mycompany2);
	
	}

}
