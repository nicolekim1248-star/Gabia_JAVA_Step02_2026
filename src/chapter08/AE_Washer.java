package chapter08;

public class AE_Washer extends AE_Appliance{

	public AE_Washer(String brand) {
		super(brand);
	}

	@Override
	void turnOn() {
		// TODO Auto-generated method stub
		super.turnOn();
		System.out.println("세탁기 가동! 빨래 시작!");
	}

	
	
}
