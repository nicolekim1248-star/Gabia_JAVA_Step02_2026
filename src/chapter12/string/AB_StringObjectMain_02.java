package chapter12.string;

public class AB_StringObjectMain_02 {

	public static void main(String[] args) {
		AB_StringObject v1 = new AB_StringObject();
		v1.setValue(v1);
		
		System.out.println(v1.getValue());
		
		//AutoBoxing
		//Integer v2 = new integer(100)'\;
		AB_StringObject v2 = new AB_StringObject();
		v2.setValue(0.21);
		System.out.println(v2.getValue());
		
		
		//--------------------------------
		int i  = (int)v2.getValue(); //UNBoxing
		System.out.println(i+2);
		
	}

}
