package chapter08;

public class AG_DmbCellPhoneMain_07 {

	public static void main(String[] args) {
		//11 Java폰 블랙

		AG_DmbCellPhone java11 = new AG_DmbCellPhone("Java 11", "Black", 1);
		
		//상속받은 필드(부보)
		System.out.println("모델: "+java11.model);
		System.out.println("색상: "+java11.color);
		
		//자식 필드
		System.out.println("체널: "+java11.channel);
		
		//전화통화구현
		java11.powerOn();
		java11.bell();
	
		java11.sendVoice("여부세여 혹시 나경이 거기 있나여?");
		java11.receiveVoice("아녀 나경이 지금 집에 없어여~");
		java11.sendVoice("네~ 이따 전화할께여~");
		java11.hangUp();
		
		java11.turnOnDmb();
		java11.changeChannelDmb(53);
		java11.turnOffDmb();
		
		java11.powerOff();
	
	}

}
