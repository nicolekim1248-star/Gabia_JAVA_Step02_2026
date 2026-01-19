package chapter18.lambda;

public class AD_StringConCatImpleMain_04 {

	public static void main(String[] args) {

		String s1 = "Hello";
		String s2 = "World";
		
		//인스턴스 변수 => 객체
		System.out.println("---인스턴스 변수 => 객체--");
		AD_StringConCatImple concat1 = new AD_StringConCatImple();
		concat1.makeString(s1, s2);
		
		System.out.println();
	
		//람다식
		AD_StringConcat concat2 = (a, b) -> System.out.println(a +", "+b);
		System.out.println("-----람다식 구현-----");
		concat2.makeString(s1, s2);
		
		System.out.println();
		//익명의 내부 클래스 방식
		System.out.println("----익명의 내부 클래스 구현----");
		//Imple 구현부
		AD_StringConcat concat3 = new AD_StringConcat() {
			
			@Override
			public void makeString(String s1, String s2) {
				System.out.println(s1 +", "+s2);
				
			}
		};//객체로 보기 때문에 세미콜론 존재
		concat3.makeString(s1, s2);
	}

}
