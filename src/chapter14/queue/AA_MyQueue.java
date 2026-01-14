package chapter14.queue;

import java.util.*;

public class AA_MyQueue {

	private ArrayList<String> list  = new ArrayList<String>();

	public void  enQueue(String data) {
		list.add(0, data); //?
	}
	
	public String deQueue() {
		int len=list.size();
		if(len == 0) {
			System.out.println("스택이 비어 있습니다."); //이게 없으면 바닥을 계속해서 긁음: underFlow
			return null;
		}
		return list.remove(0); //?
	}

	@Override
	public String toString() {
		return list.toString();
	}
	
	
}
