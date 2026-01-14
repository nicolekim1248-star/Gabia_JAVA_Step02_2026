package chapter08;

public class AJ_DriverMain_10 {

	public static void main(String[] args) {

		AJ_Driver driver = new AJ_Driver();
		AJ_Bus bus1004 = new AJ_Bus();
		AJ_Vehicle v1 = new AJ_Bus();
		
		driver.drive(new AJ_Bus());
		System.out.println("----");
		
		driver.drive(bus1004);
		
		System.out.println("----");
	
		driver.drive(v1);
		driver.drive(new AJ_Taxi());
		
		
		
	}

}
