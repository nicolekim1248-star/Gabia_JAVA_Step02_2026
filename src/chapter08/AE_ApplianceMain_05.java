package chapter08;

public class AE_ApplianceMain_05 {

	public static void main(String[] args) {

		AE_Tv tv1 = new AE_Tv("삼성");
		tv1.turnOn();
		tv1.turnOff();
		System.out.println("---------------------------");
		AE_Appliance washer1 = new AE_Washer("LG");
		washer1.turnOn();
		washer1.turnOff();
		System.out.println("---------------------------");

		AE_Appliance[] list = new AE_Appliance[3]; //참조 공간 확보
		list[0]=new AE_Washer("LG");
		list[1]=new AE_Tv("삼성");
		list[2]=new AE_Washer("대우");

		for(AE_Appliance a:list) {
			a.turnOff();
		}
	}

}

