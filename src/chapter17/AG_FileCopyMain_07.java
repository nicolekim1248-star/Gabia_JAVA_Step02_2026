package chapter17;

import java.io.*;

public class AG_FileCopyMain_07 {

	public static void main(String[] args) {

		// 원본 및 복사 파일 경로 설정
		String sourceFile = "IOStream.txt";
		String destFile = "copy.txt";

		// BufferedInputStream으로 읽어들여서 BufferedOutputStream으로 복사해서 저장
		try(BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sourceFile));
			BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destFile))){
			
			byte[] buffer = new byte[1024];
			int byteRead;
			
			while((byteRead=bis.read(buffer)) != -1) {
				//1024KB씩 0부터 시작해서 내용복사하여 파일에 저장
				bos.write(buffer, 0, byteRead);
			}//while
			System.out.println("파일 저장 성공!");
		} catch (Exception e) {
			System.err.println("파일 복사중 오류 발생: "+e.getMessage());

		}


	}

}
