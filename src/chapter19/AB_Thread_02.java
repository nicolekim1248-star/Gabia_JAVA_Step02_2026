package chapter19;

public class AB_Thread_02 extends Thread{

	private int[] temp;
	
	public AB_Thread_02() {
		temp= new int[10];
		for(int i=0; i<temp.length; i++)
			temp[i] = i;
		
	}	
	
	@Override
	public void run() {
		for(int i:temp) {
			try {
				Thread.sleep(1000); //1second
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			System.out.println("temp: "+temp[i]);
		}

	}
	
}
