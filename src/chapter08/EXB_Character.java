package chapter08;

import java.util.Scanner;

public class EXB_Character {
	
	static int power;
	
	public  static void scan() {
		Scanner sc = new Scanner(System.in);
		System.out.print("공격하세요!(1-30): ");
		power = sc.nextInt();
		
	}

	int attack() {
		return -1;
	}
	
	
}
