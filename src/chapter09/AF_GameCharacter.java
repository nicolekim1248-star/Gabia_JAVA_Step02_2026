package chapter09;

public abstract class AF_GameCharacter {
	// 공통 메서드
	private void enterBattlefield() {
		System.out.println("[입장] 캐릭터가 전장에 등장");
	}

	private void leaveBattlefield() {
		System.out.println("[퇴장] 캐릭터가 전장을 떠남");
	}

	private void win() {
		System.out.println("[🎉🎉🎉🎉🎉🎉 승리 🎉🎉🎉🎉🎉🎉]");
	}
	// 하위 클래스가 반드시 구현해야 하는 추상메서드
	protected abstract void atack();

	protected abstract void useUItimate();
	
	// 템플릿 메서드
	public final void fight() {
		enterBattlefield();
		atack();
		useUItimate();
		leaveBattlefield();
		win();
	}
}
