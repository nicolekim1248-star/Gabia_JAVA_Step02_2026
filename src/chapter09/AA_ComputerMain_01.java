package chapter09;

public class AA_ComputerMain_01 {
	public static void main(String[] args) {
		
//		//추상클래스는 객체를 만들 수 없음
//		Computer c1 = new Computer(); 
//		Computer c1 = new NoteBook(); 
		
		
		AA_Computer c3 = new AA_DeskTop();
		
		c3.typing(); //DeskTop
		c3.display(); //DeskTop
		
		AA_Computer c4 = new AA_MyNoteBook();
		
		c4.display(); //NoteBook
		c4.typing(); //MyNoteBook
		
		
	}
}
