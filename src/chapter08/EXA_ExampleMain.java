package chapter08;

import java.util.Scanner;

public class EXA_ExampleMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("정수a 입력: ");
		int a = sc.nextInt();
		
		System.out.print("정수b 입력: ");
		int b = sc.nextInt();
		
		
		
		
		
		EXA_Example_01[] calculators = { new EXA_CalPlus(), new EXA_CalMinus() };
		//방법1
		for(EXA_Example_01 i : calculators)
			System.out.println(i.getClass().getSimpleName()+": "+i.getResult(a, b));
		
		System.out.println("--------------------------------------------------------");
		//방법2
		int plus = calc(new EXA_CalPlus(),a,b);
		System.out.println("두 수의 합: "+plus);

		int mn = calc(new EXA_CalMinus(),a,b);
		System.out.println("두 수의 차: "+mn);
		
		System.out.println("--------------------------------------------------------");
		
		//방법 3 
		calc2(new EXA_CalPlus(),a,b);
		calc2(new EXA_CalMinus(),a,b);
		
	}
	//방법 1,2
	public static int calc(EXA_Example_01 ex, int a, int b) {
		return ex.getResult(a, b); }
	
	//방법 3
	public static void calc2(EXA_Example_01 ex, int a, int b) {
		System.out.println(ex.getClass().getSimpleName()+": "+ex.getResult(a, b));}

}
