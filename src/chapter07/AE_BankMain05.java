package chapter07;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class AE_BankMain05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//일산점 031-123-5678
		//종로점 02-456-7891
	
		
		String point = JOptionPane.showInputDialog("지점명");
		String tel = JOptionPane.showInputDialog("전화번호");

		AE_Bank bank1 = new AE_Bank(point, tel);
		System.out.println(point+"퇴직연금의 이자를 입력: ");
		AE_Bank.interest=sc.nextFloat();
		
		String point2 = JOptionPane.showInputDialog("지점명");
		String tel2 = JOptionPane.showInputDialog("전화번호");
		AE_Bank bank2 = new AE_Bank(point2, tel2);

		//이자율 5.3f

		
		bank1.getBank();
		bank2.getBank();





	}

}
