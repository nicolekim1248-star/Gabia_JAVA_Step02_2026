package chapter09;

public class AF_GameMain_06 {
	
	public static void main(String[] args) {
		
		game(new AF_Warrior());
		System.out.println("----------캐릭터 변경----------");
		game(new AF_Wizard());
	}
	
	public static void game(AF_GameCharacter gg) {
		gg.fight();
	}
}
