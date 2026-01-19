package chapter18.lambda;

@FunctionalInterface
interface Myfunction {

	public int square(int x);

}

public class Quiz {

	public static void main(String[] args) {

		Myfunction mf = x -> x*x;
		System.out.println("12의 제곱근: "+mf.square(12));
		
	}

}
