package chapter10.MultiInterface;

public interface AB_Buy {
	void buy();

	default void order() {
		System.out.println("구매 주문");
	}
}
