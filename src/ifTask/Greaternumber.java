package ifTask;

public class Greaternumber {
	int num1,num2;
	public int findGreater(int num1, int num2) {
		if(num1>num2) {
			return num1;
		}
		if(num2>num1) {
			return num2;
		}
		return num2;
	}
	
	public static void main(String[] args) {
		Greaternumber obj = new Greaternumber();
		System.out.println("greater number (10,25): "+obj.findGreater(10,25));

	}

}
