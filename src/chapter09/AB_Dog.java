package chapter09;

public class AB_Dog extends AB_Animal{
	
	public AB_Dog() {
		this.kind="포유류";
	}

	@Override
	public void sound() {
		System.out.println("왕왕~~~~~~");
	}

}
