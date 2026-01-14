package chapter12.clone;

class Book implements Cloneable{
	String title;

	public Book(String title) {
		this.title = title;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	
	@Override
	public String toString() {
		return title;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// 복사기능 부여
		return super.clone();
	}
	
	
	
	
}
public class AC_MyBook_03 {

	public static void main(String[] args) throws CloneNotSupportedException {

		Book book1 = new Book("어린 왕자");
		
		System.out.println(book1);
		Book book2 =(Book) book1.clone();
		System.out.println(book2);

		book2.setTitle("작은아씨들");
		System.out.println(book2);
		
	}

}
