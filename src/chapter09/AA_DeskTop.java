package chapter09;

public class AA_DeskTop extends AA_Computer {

	//추상 클래스를 상속 받으면 추상메서드는 반드시 구현해야 한다.
	@Override
	public void display() {
		System.out.println("Desktop Display()");
	}

	@Override
	public void typing() {
		System.out.println("Desktop typing()");
	}
	
}
