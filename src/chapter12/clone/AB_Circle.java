package chapter12.clone;

public class AB_Circle implements Cloneable {
	
	AB_Point point;
	int radius;
	
	public AB_Circle(int x, int y, int radius) {
		point = new AB_Point(x,y);
		this.radius=radius;		
	}

	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}


	@Override
	public String toString() {
		return "Circle [point=" + point + ", radius=" + radius + "]";
	}
	
	
}
