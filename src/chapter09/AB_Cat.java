package chapter09;

public class AB_Cat extends AB_Animal{
	
	public AB_Cat() {
		this.kind="포유류";
	}

	@Override
	public void sound() {
		System.out.println("냥냥~~~~~~");
	}

}
