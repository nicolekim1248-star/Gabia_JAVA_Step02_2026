package chapter09;

public class AE_CarMain_05 {

	public static void main(String[] args) {
		
		method(new AE_AICar());
		System.out.println("------------------");
		method(new AE_ManualCar());

	}

	public static void method(AE_Car c) {
		c.run();
	}
}
