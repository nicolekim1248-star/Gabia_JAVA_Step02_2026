package chapter09;

public class AD_PhoneMain04 {

	public static void main(String[] args) {

//		Phone p = new Phone("나는 매개");
		
		AD_SmartPhone sp = new AD_SmartPhone("나경이");
		
		System.out.println(sp.owner+"꺼");
		
		sp.turnOn();
		sp.intersearch();
		sp.turnOff();
		
	}

}
