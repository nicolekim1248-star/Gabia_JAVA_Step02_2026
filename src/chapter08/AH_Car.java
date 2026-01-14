package chapter08;

public class AH_Car {

	public int speed;

	public void speedUp() {
		speed += 1;
	}
	
	public final void stop() { //final 상수
		System.out.println("자동차 정지!");
		speed = 0;
	}
	
}
