package ifelsetask;

public class Positivenegative {
	int num;
	public void checkNumber(int num) {
		if(num>=0) {
			System.out.println("given number is positive");
		}
		else {
			System.out.println("given number is negative");

		}
	}
	public static void main(String[] args) {
		Positivenegative obj = new Positivenegative();
		obj.checkNumber(-9);

	}

}
