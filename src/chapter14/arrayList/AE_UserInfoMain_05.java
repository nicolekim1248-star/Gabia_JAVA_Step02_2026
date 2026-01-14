package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class AE_UserInfoMain_05 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		// UserInfo타입의 ArrayList -> arr
		ArrayList<AE_UserInfo> arr = new ArrayList<AE_UserInfo>();

		while(true) {
			AE_UserInfo u = new AE_UserInfo();
			System.out.print("아이디 생성(x) 입력시 종료: ");
			u.setId(scan.next());
			
			if(u.getId().equals("x")) {
				System.out.println("시스템 종료");
				return;
			}else {
				System.out.print("패스워드 입력: ");
				u.setPwd(scan.nextInt());
				
			}arr.add(u);
			for(AE_UserInfo u2 : arr) {
				System.out.println(u2.getId());
				System.out.println(u2.getPwd());
			}		
		

		}

	}

}
