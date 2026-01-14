package chapter07;

import chapter08.AC_A_03;

public class AE_Bank extends AC_A_03{

	private String point; //지점명
	private String tel; //전번
	static float interest; //은행이자

	

	//생성자(지점명, 전번)
	public AE_Bank(String point, String tel) {
		this.point = point;
		this.tel = tel;
		
	}


	public String getPoint() {
		return point;
	}


	public void setPoint(String point) {
		this.point = point;
	}


	public String getTel() {
		return tel;
	}


	public void setTel(String tel) {
		this.tel = tel;
	}


	public static float getInterest() {
		return interest;
	}


	public static void setInterest(float interest) {
		AE_Bank.interest = interest;
	}


	// 결과 출력 메서드
	public void getBank() {
		System.out.println("지점: " + point + "\n" + "전화번호: " + tel + "\n은행이자: " + interest);
	}


}
