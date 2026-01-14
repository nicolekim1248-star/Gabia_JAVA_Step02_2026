package chapter11;

import javax.swing.JOptionPane;

class Out {
	static int a=1;
	public class In{
		//필드
		
		//생성자
		
		//메서드
		public String Infun() {
			return a + "번쨰 Non-Static 내부";
		}
	}
}
public class AA_NonStatic_01{
	
	public static void main(String[] args) {
		
		//1. out class
		Out obj1 = new Out();
		//2. In Class
		Out.In obj2 = obj1.new In();
		String str = obj2.Infun();
		
		JOptionPane.showMessageDialog(null, str + "\n Success");
	} 
	
}