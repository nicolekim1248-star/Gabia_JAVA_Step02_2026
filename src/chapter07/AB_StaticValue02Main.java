package chapter07;

import chapter08.AC_A_03;

public class AB_StaticValue02Main extends AC_A_03 {

	public static void main(String[] args) {
		
			
		AB_StaticValue02 obj1 = new AB_StaticValue02();
		AB_StaticValue02 obj2 = new AB_StaticValue02();
		
		obj1.a=10;
		obj1.b=20;
		
		System.out.println("obj1.a: "+obj1.a+" | obj1.b: "+obj1.b);
		
		obj2.a=100;
		obj2.b=200;
		
		System.out.println("obj2.a: "+obj2.a+" | obj2.b: "+obj2.b);
		System.out.println("---------------------------------------");
		System.out.println("obj1.a: "+obj1.a+" | obj1.b: "+obj1.b); //b는 스태틱 공용 저장방(젤 마지막 값으로 저장됨)

		obj2.a = 100;
		obj2.b = 300;
		System.out.println("---------------------------------------");
		System.out.println("obj2.a: " + obj2.a + " | obj2.b: " + obj2.b);
		System.out.println("obj1.a: " + obj1.a + " | obj1.b: " + obj1.b);
		
	}

}
