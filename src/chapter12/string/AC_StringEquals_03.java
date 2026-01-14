package chapter12.string;

public class AC_StringEquals_03 {
	
	public static void main(String[] args) {
		String strVar1 = new String("홍길동");
		String strVar2 = "홍길동"; //상수풀(jvm에서 특별관리하는 메모리 영역 -> Constant pool)
		
		//외부 메모리 주소 비교
		if(strVar1==strVar2)
			System.out.println("같은 String 객체를 참조");
		else
			System.out.println("다른 String 객체를 참조");
		
		//------------------------------------
		
		//내부 메모리 주소 비교
		if(strVar1.equals(strVar2))
			System.out.println("같은 String 객체를 참조");
		else
			System.out.println("다른 String 객체를 참조");
		
		System.out.println();
		String str1 = new String("test");
		String str2 = new String("test");
		
		System.out.println(str1==str2);//f //heap 
		System.out.println(str1.equals(str2));//t //data
		
		String str = "abc"; //상수풀
		String str3 = "abc";
		System.out.println(str==str3);//t
		System.out.println(str.equals(str3));//t 
		
		Integer i1 = new Integer(100);
		Integer i2 = new Integer(100);
		
		System.out.println(i1==i2); //f
		System.out.println(i1.equals(i2));//t 
		
	}
}
