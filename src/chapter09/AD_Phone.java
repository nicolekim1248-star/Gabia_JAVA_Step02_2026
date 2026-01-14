package chapter09;

public abstract class AD_Phone {

	public String owner;
	
	public AD_Phone(String owner) {
		this.owner=owner;
	}
	
	public void turnOn() {
		System.out.println("전원을 킵니다.");
	}
	public void turnOff() {
		System.out.println("전원을 끕니다.");
	}
}
