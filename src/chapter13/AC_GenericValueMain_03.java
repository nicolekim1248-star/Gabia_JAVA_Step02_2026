package chapter13;

public class AC_GenericValueMain_03 {

	public static void main(String[] args) {

		AC_GenericValue<String> v1 = new AC_GenericValue<String>();
		v1.setValue("Hello");
		System.out.println(v1.getValue());
	
		AC_GenericValue<Character> v2 = new AC_GenericValue<Character>();
		v2.setValue('A');
		System.out.println(v2.getValue());

		AC_GenericValue<Integer> v3 = new AC_GenericValue<Integer>();
		v3.setValue(100);
		System.out.println(v3.getValue());

		AC_GenericValue<Double> v4 = new AC_GenericValue<Double>();
		v4.setValue(3.141592);
		System.out.println(v4.getValue());
		
	}

}
