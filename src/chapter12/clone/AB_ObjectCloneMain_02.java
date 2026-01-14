package chapter12.clone;

public class AB_ObjectCloneMain_02 {
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		AB_Circle c1 = new AB_Circle(10, 20, 30);
		AB_Circle c1copy = (AB_Circle)c1.clone();
		
		
		System.out.println(c1); 
		System.out.println(c1copy.toString());
		
		//hash
		System.out.println(System.identityHashCode(c1));
		System.out.println(System.identityHashCode(c1copy));
	}
}
