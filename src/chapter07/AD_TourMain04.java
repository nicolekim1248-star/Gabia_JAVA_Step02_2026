package chapter07;

import java.util.Scanner;

import chapter08.AC_A_03;

public class AD_TourMain04 extends AC_A_03 {

	
	public static void main(String[] args) {
		

		Scanner scan = new Scanner(System.in);
		System.out.print("관광객 수: ");
		int n = scan.nextInt();

		// 초기화를 통해 참조메모리 확보(Guide의 객체 갯수)
		//guide1.guest[0]~guide.guest[4]
		AD_Guide guide1 = new AD_Guide(n);

		System.out.println();
		System.out.println("관광객 등록");
		//이름 성별
		for(int i=0; i<n; i++) {
			System.out.print("이름 입력: ");
			String a=scan.next();
			guide1.guest[i].setName(a);

			System.out.print("성별 입력(M/F): ");
			String b=scan.next();
			guide1.guest[i].setGender(b);
		}

		System.out.println("---------관광객 리스트---------");



		outer:while(true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");

			int select = scan.nextInt();
			
			
			switch(select) {
			case 1: 
				for(int i=0; i<n; i++) {
					System.out.print((i+1)+". 관광객 이름: "+guide1.guest[i].getName());
					System.out.print(", 성별: "+guide1.guest[i].getGender());
					System.out.println(", 목적지: "+AD_Guide.getPoint());

					
				}
				System.out.println("------------------------------");
				break;
			
			case 2:
				System.out.println("변경할 목적지 입력: ");
			
				AD_Guide.setPoint(scan.next());
				System.out.println("최종 목적지: "+ AD_Guide.getPoint());
				System.out.println("------------------------------");
				break;
				
			case 3:
				System.out.println("종료합니다.");
				break outer;
				
			}



		}//while




	}

}
