package chapter18.lambda;

public class AA_AddMain_01 {

	public static void main(String[] args) {
		// Lamda: 메서드 이름이 없음 -> 매개변수를 활용한 수행문만 존재
		AA_Add addF = (x, y) -> x+y;
		System.out.println(addF.add(1, 8));
		
	}

}
