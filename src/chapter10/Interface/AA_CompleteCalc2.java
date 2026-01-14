package chapter10.Interface;

public class AA_CompleteCalc2 extends AA_CompleteCalc1{

	@Override
	public int tim(int num1, int num2) {
		// TODO Auto-generated method stub
		return num1*num2;
	}

	@Override
	public int div(int num1, int num2) {
		if(num2 !=0 )
			return num1/num2;
		else 
			return ERROR;
	}

	@Override
	public void description() {
		super.description();
		System.out.println("공학용 계산기 추가합니다.");
		
	}
	
	public void showInfo() {
		System.out.println("calc 인터페이스를 구현함");
	}
	
}
