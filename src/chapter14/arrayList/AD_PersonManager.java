package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class AD_PersonManager {

	public void personMgr() {
		
		int select;
		AD_Person p;
		
		//Person 객체들만 저장할 ArrayList
		ArrayList<AD_Person> personarr = new ArrayList<AD_Person>();
	
		
		while(true) {	
			System.out.print("(1)회원가입, (2)정보삭제,(3)정보검색,(4)종료:");
			Scanner scan = new Scanner(System.in);
			select = scan.nextInt();
			
			switch(select) {
			case 1:
				System.out.println("========회원가입========");
				p = new AD_Person();
				
				System.out.print("이름: ");
				p.setName(scan.next());
				
				System.out.print("나이: ");
				p.setAge(scan.nextInt());
				
				System.out.print("연락처: ");
				p.setTel(scan.next());
			
				personarr.add(p);
				
				System.out.println("!!!회원가입 완료!!!");
				
				break;
			case 2:
				System.out.println("========정보삭제========");
				System.out.println("-가입한 사용자 리스트-");
				for(int k =0;k<personarr.size();k++) {
					System.out.println(personarr.get(k).getName());
				}
				System.out.print("삭제하고 싶은 사람의 이름 입력: ");
				
				String s = scan.next();
				for(int i =0;i<personarr.size();i++) {
					if(s.equals(personarr.get(i).getName())) {
						personarr.remove(i);
						System.out.println(s+"님의 정보가 삭제됨.");
						break;
					}else {
						if(i+1 == personarr.size())
							System.out.println("존재하지 않는 회원입니다.");
					}
				}
				
				break;
			case 3:
				System.out.println("========정보검색========");
				//확장 for문
				for (AD_Person p1 : personarr) {
				    System.out.println(
				        p1.getName() + "님 | 나이: " + p1.getAge() + " | 연락처: " + p1.getTel()
				    );
				}
				
				//Iterator 쓰기
//				Iterator<Person> p2 = personarr.iterator();
//				while(p2.hasNext()) {
//						p = p2.next();
//						System.out.println("이름: "+p.getName());
//						System.out.println("나이: "+p.getAge());
//						System.out.println("연락처: "+p.getTel());
//				}
				break;

				
			default:
				System.out.println("프로그램 종료");
				return;
			}//switch
		}//while
		
	}//personMgr
	
}//class PersonManager
