package chapter10.Interface;

public class AC_SmartTv extends AB_InterTest02 implements AC_Remote, AC_Searchable {

	//멤버변수
	private int volume;
	
	
	@Override
	public void search(String url) {
		System.out.println(url + "을(를) 검색합니다.");
		
	}

	@Override
	public void turnOn() {
		System.out.println("TV를 켜용");
	}

	@Override
	public void turnOff() {
		System.out.println("TV를 꺼용");
	}

	@Override
	public void setVolume(int volume) {
		if(volume > AC_Remote.MAX_VOLUME) {
			this.volume=AC_Remote.MAX_VOLUME;
		}else if(volume < AC_Remote.MIN_VOLUME) {
			this.volume=AC_Remote.MIN_VOLUME;
		}else {
			this.volume=volume;
		}
		System.out.println("현재 티비 볼륨: "+ this.volume);
		
	}

}
