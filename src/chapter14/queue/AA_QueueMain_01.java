package chapter14.queue;

public class AA_QueueMain_01 {

	public static void main(String[] args) {

		//queue = 선입선출, stack = 후입선출
		AA_MyQueue queue = new AA_MyQueue();
		
		queue.enQueue("A");
		queue.enQueue("B");
		queue.enQueue("C");

		System.out.println(queue);

		System.out.println(queue.deQueue());
		System.out.println(queue.deQueue());
		System.out.println(queue.deQueue());

		System.out.println(queue);

	}

}
