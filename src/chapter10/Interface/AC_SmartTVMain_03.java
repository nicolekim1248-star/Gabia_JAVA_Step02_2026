package chapter10.Interface;

public class AC_SmartTVMain_03 {
	public static void main(String[] args) {
		
		AC_SmartTv tv = new AC_SmartTv();
		
		tv.turnOn();
		tv.search("먹방 asmr");
		tv.setVolume(5);
		tv.setVolume(2);
		tv.turnOff();
		
		AC_Remote r = new AC_SmartTv();
		r.turnOn();
//		r.search("먹방 asmr"); //못읡음
		r.setVolume(5);
		r.setVolume(2);
		r.turnOff();
		
		AC_Searchable sa = new AC_SmartTv();
//		sa.turnOn();
		sa.search("먹방 asmr");
//		sa.setVolume(5);
//		sa.setVolume(2);
//		sa.turnOff();
		
	}
}
