package chapter13;


public class AD_GenericContainerMain_04 {

	public static void main(String[] args) {
		// 문자열 아이템을 저장하는 객체(StringContainer)
		AD_GenericContainer<String> stringContainer = new AD_GenericContainer<String>(5);

		stringContainer.addItem("apple");
		stringContainer.addItem("banana");
		stringContainer.addItem("Cherry");

		stringContainer.printItems();
		
//		String[] stringArray = { "1", "2", "3", "4", "5"};
//		System.out.println("sum of int array: "+stringContainer.sum(stringArray));

		AD_GenericContainer<Integer> intContainer = new AD_GenericContainer<Integer>(5);

		intContainer.addItem(10);
		intContainer.addItem(20);
		intContainer.addItem(30);
		intContainer.printItems();

		Integer[] intArray = { 1, 2, 3, 4, 5 };
		System.out.println("sum of int array: "+intContainer.sum(intArray));
		System.out.println("sum of int array: "+stringContainer.sum(intArray));
		
		
		// 실수 아이템을 저장하는 객체(doubleContainer)
		AD_GenericContainer<Double> doubleContainer = new AD_GenericContainer<Double>(5);

		doubleContainer.addItem(1.14);
		doubleContainer.addItem(2.14);
		doubleContainer.addItem(3.14);

		doubleContainer.printItems();

		//
	}

}
