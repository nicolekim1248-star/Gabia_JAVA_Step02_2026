package chapter10.MultiInterface;

public interface AB_Sell {
	void sell();

	default void order() {
		System.out.println("판매 주문");
	}

	default void sellorder() {
		System.out.println("판매 주문");
	}
}
