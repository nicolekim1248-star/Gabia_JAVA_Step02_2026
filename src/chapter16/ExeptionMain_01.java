package chapter16;

public class ExeptionMain_01 {

	public static void main(String[] args) {
		
		String[] sarr = {"soldesk", "developer", "course"};
		
		for(int i = 0; i<sarr.length;i++) {
			try {
				System.out.println(sarr[i]);
			} catch (Exception e) {
				System.err.println("예외 발생");
				System.err.println(e.getMessage());
			}
			
			
		}
	}
}
