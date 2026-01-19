package chapter16;

public class ExeptionMain_02 {

	public static void main(String[] args) {

		int var = 50;
		int data = 0;
		
		try {
			System.out.println(var/data);
		} catch (NumberFormatException | ArithmeticException nae) {
			System.err.println("0이 아닌 숫자로만 입력하시오.");
			
		}catch (Exception e) {
			System.err.println("예외 발생");
			System.err.println(e.getMessage());
		}
		
		System.out.println("프로그램 종료");

	}

}
