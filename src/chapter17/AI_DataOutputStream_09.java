package chapter17;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class AI_DataOutputStream_09 {

	public static void main(String[] args) {

		String filePath = "datastream_output.dat";

		//DataOutputStream을 사용하여 기본형 데이터를 파일에 저장
		try(DataOutputStream dos = new DataOutputStream(new FileOutputStream(filePath))) {
			dos.writeUTF("Hello, DataOutputStream!");
			dos.writeInt(123);
			dos.writeDouble(3.141592);
			System.out.println("파일 저장 성공");
		} catch (Exception e) {
			e.printStackTrace();
		}

		//		----------------------------------------------------------------

		//DataInputStream을 사용하여 기본형 데이터 파일 읽기
		try(DataInputStream dis = new DataInputStream(new FileInputStream(filePath))) {
			
			String message = dis.readUTF();
			int num = dis.readInt();
			double decimal = dis.readDouble();
			
			System.out.println("파일에서 읽은 데이터");
			System.out.println("Message: "+message);
			System.out.println("Number: "+num);
			System.out.println("Decimal: "+decimal);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
