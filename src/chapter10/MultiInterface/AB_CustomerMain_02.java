package chapter10.MultiInterface;

public class AB_CustomerMain_02 {

	public static void main(String[] args) {

		AB_Customer cus = new AB_Customer();

		System.out.println("------BUY------");
		AB_Buy buyer = cus;
		buyer.buy();
		buyer.order();

		System.out.println("------SELL------");
		AB_Sell seller = cus;
		seller.sell();
		seller.sellorder();
		seller.order();

		// seller 부모 | Customer 자식
		if (seller instanceof AB_Customer) {
			AB_Customer customer2 = (AB_Customer) seller;
			System.out.println("-------Down Chasting-------");
			customer2.buy();
			customer2.sell();
			customer2.sellorder();
			customer2.order();
		} // if


		}




	}
