package chapter08;

public class AH_SportCarMain_08 extends AH_Car{

	@Override
	public void speedUp() {
		speed += 10;
		System.out.println("speed: "+speed);
	}
	
	//*final은 오버라이딩 안됨!
//	@Override
//	public final void stop() { //final 상수
//		System.out.println("자동차 정지!");
//		speed = 0;
//	}
//	
	

	public static void main(String[] args) {
		
		AH_SportCarMain_08 ac = new AH_SportCarMain_08();
		
		ac.speedUp();
		ac.stop(); //부모꺼

	}

}
