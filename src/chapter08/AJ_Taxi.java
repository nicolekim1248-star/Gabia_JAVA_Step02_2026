package chapter08;

public class AJ_Taxi extends AJ_Vehicle{
	private int taxiNum = 1005;
	@Override
	public void run() {
		System.out.println(taxiNum+"번 택시가 달려요.");
	}
}
