package chapter09;

public class AB_AnimalMain_02 {

	public static void main(String[] args) {
		
		animalSound(new AB_Dog());
		animalSound(new AB_Cat());
		
	}
	//animalSound 메서드 만들어서 사용
	public static void animalSound(AB_Animal a) { 
		a.sound();
	}

}
