package chapter18.lambda;

public class AB_MyNumberMain_02 {

	public static void main(String[] args) {
		
		//lambda활용
		AB_MyNumber max = (x, y) -> (x>=y) ? x:y;
		System.out.println(max.getMax(10, 30));
		
		//일반적인 활용
		AB_MyNumber aa  = new AB_MyNumber() {
			
			@Override
			public int getMax(int x, int y) {
				int max =  (x>=y) ? x:y;
				return max;
			}
		};//
		System.out.println(aa.getMax(10, 30));
		
	}
}
