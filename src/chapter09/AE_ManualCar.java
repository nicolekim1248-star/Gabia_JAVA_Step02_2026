package chapter09;

public class AE_ManualCar extends AE_Car{

	@Override
	public void drive() {
		System.out.println("사람이 운전해요.");
		System.out.println("사람이 핸들을 조작해요.");
	}

	@Override
	public void stop() {
		System.out.println("브레이크로 정지함!");
	}

}
