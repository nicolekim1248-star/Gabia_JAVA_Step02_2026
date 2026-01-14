package chapter15.hashmap;

public class AG_Student {

	public int sno;
	public String name;
	
	
	public AG_Student(int sno, String name) {
		this.sno = sno;
		this.name = name;
	}


	@Override
	public int hashCode() {
		return sno+name.hashCode();
	}


	@Override
	public boolean equals(Object obj) {
	
		if(obj instanceof AG_Student) {
			AG_Student student = (AG_Student)obj;
			return (sno == student.sno)&&(name.equals(student.name));
		}
		
		return false;
		
	}


	@Override
	public String toString() {
		return "Student [sno=" + sno + ", name=" + name + "]";
	}
	
	
}
