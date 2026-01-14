package chapter14.treeSet;

public class AC_Student implements Comparable<AC_Student>{
	
	//필드
	private String name;
	private int score;
	
	//생성자
	public AC_Student(String name, int score) {
		this.name = name;
		this.score = score;
	}

	//메서드
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", score=" + score + "]";
	}

	@Override
	public int compareTo(AC_Student other) {
		
//		return Integer.compare(this.score, other.score); //오름차순
		return Integer.compare(this.score, other.score)*-1; //내림차순
	}
	
	
	
	
}
