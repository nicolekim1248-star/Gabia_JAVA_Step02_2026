package chapter08;

import java.util.Scanner;

public class EXB_Example02Main {

	public static void main(String[] args) {
		
		EXB_Character.scan();
		//방법 1
		EXB_Character[]	character = {new EXB_Warrior(),new EXB_Mage()};
		
		
		for(EXB_Character c:character) {
			System.out.println(c.getClass().getSimpleName()+"의 공격력: "+ c.attack());
		}
		System.out.println("------------------");
		
		
		

//		//방법 3
//		c2(new Warrior());
//		c2(new Mage());
		
	}
	

//	
//	static void c2(Character c) {
//		System.out.println(c.getClass().getSimpleName()+"의 공격력: "+ c.getInfo());
//	}

}
