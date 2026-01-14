package chapter12.hashcode;

public class KeyMain {

	public static void main(String[] args) {

		Key hashKey1 = new Key(1);
		Key hashKey2 = new Key(1);
		Key hashKey3 = new Key("1");
		Key hashKey4 = new Key("1");
		
		System.out.println(hashKey1);
		System.out.println(hashKey2);
		System.out.println(hashKey3);
		System.out.println(hashKey4);
		
		//int hash 비교
		if(hashKey1.equals(hashKey2)) {
			System.out.println("true");
		}else {
			System.out.println("false");
		}
		
		
		
		//String hash 비교
		if(hashKey3.equals(hashKey4)) {
			System.out.println("true");
		}else {
			System.out.println("false");
		}
		
		//String 내용 비교-> String만 가능
		if(hashKey3.name.equals("1")) {
			System.out.println("true");
		}else {
			System.out.println("false");
		}
	}

}
