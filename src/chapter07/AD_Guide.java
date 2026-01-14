package chapter07;

import java.util.Scanner;

public class AD_Guide {
	
	//필드
	private static String point;
	AD_Guest[] guest; //String[] str=new String[5];
	Scanner scan;
	
	//생성자
//	public AD_Guide() {
//		// TODO Auto-generated constructor stub
//	}
	
	public AD_Guide(int n) {
		//목적지
		point="발리";
		//관광객수 만큼 메모리 참조 공간 확보
		guest=new AD_Guest[n];// null
		
		//null대신 객체 선언
		for(int i=0;i<n;i++) {
			guest[i]=new AD_Guest();
		}
		
	}
	
	
	public static void setPoint(String point) {
		AD_Guide.point = point;
	}


	public static String getPoint() {
		return point;
	}
	
	
	
	
	
	

}
