package chapter14.queue;

import java.util.*;
public class Message_Main {

	public static void main(String[] args) {
		
		Queue<Message> messageQueue = new LinkedList<Message>();
		
		Message lee= new Message("sendMail", "이호준");
		messageQueue.offer(lee);
		messageQueue.offer(new Message("sendSMS", "김지영"));
		messageQueue.offer(new Message("sendEmail", "김민주"));

		while(!messageQueue.isEmpty())	{
			Message message = messageQueue.poll(); //출력 Queue -> 선입선출 
			
			switch (message.command){
			case "sendMail": 
				System.out.println(message.to+"님에게 메일을 보냄.");
				break;
				
			case "sendSMS": 
				System.out.println(message.to+"님에게 문자를 보냄.");
				break;
				
			case "sendEmail": 
				System.out.println(message.to+"님에게 이메일을 보냄.");
				break;
			
			
			
			}
		}
		
		
		
	}

}
