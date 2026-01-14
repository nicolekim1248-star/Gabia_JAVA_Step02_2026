package chapter14.stack;

import java.util.Stack;


//ArrayList: 단순한거
//LinkedList: Update, Delete가 많을때
//Stack: 순차처리 보안
public class AA_StackTest_01 {

	public static void main(String[] args) {
		// 
		Object obj;
		
		Stack<Object> st = new Stack<>();
		
		if(st.empty()) {
			for(int i=0; i<3; i++) {
				st.push(new String("Hi"+i));
				System.out.println("입력: "+i+"번째: "+st.peek());
			}
		}
		
		//하나 출력
		System.out.println();
		System.out.println("현재 출력 데이터: "+st.pop());
		System.out.println("현재 Top의 위치(peek): "+st.peek());
		System.out.println();
		System.out.println("현재 출력 데이터: "+st.pop());
		System.out.println("현재 Top의 위치(peek): "+st.peek());
		st.push(new String("everybody"));
		System.out.println();
		System.out.println("현재 출력 데이터: "+st.pop());
		
		st.push(new String("Happy Monday"));
		System.out.println();
		System.out.println("현재 출력 데이터: "+st.pop());
		
	}

}
