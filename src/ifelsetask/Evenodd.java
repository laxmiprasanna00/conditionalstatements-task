package ifelsetask;

public class Evenodd {
	int num;
	public void evenOdd(int num) {
		if(num%2==0) {
			System.out.println("given number is Even");
		}
		else {
			System.out.println("given number is Odd");
		}
	}

	public static void main(String[] args) {
		Evenodd obj = new Evenodd();
		obj.evenOdd(9);

	}

}
