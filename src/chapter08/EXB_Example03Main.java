package chapter08;

public class EXB_Example03Main {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EXB_Character.scan();
		//방법 2
		System.out.println("Warrior의 공격력: "+c1(new EXB_Warrior()));
		System.out.println("Mage의 공격력: "+c1(new EXB_Mage()));
		c2();
	}
	
	static int c1(EXB_Character c) {
		return c.attack();
	}
	
	static void c2() {
		EXB_Character[]	character = {new EXB_Warrior(),new EXB_Mage()};
		for(EXB_Character c:character) {
			System.out.println(c.getClass().getSimpleName()+"의 공격력: "+ c.attack());
		}
		
	}
	
}
