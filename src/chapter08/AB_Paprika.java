package chapter08;

public class AB_Paprika extends AB_Vegetable{

	private String color;
	private int price;
	private String name;
	
	//
	
	//setter
	public void Set2(String a, int b, String c) {
		color=a;
		price=b;
		name=c;
	}
	
	public void Disp1() {
		System.out.println("-----Paprika-----");
		System.out.println("분류: "+sort);
		System.out.println("계절: "+season);
		System.out.println("이름: "+super.name); //super.name 부모클래스의 기본 생성자를 이용하여 선언

	}

	public void Disp2() {
		System.out.println("-----Paprika-----");
		
		System.out.println("색상: "+color);
		System.out.println("가격: "+price);
		System.out.println("이름: "+name);
		
	}
	
}
