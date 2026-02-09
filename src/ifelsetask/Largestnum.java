package ifelsetask;

public class Largestnum {
int a,b,c;
public void largestofThree(int a, int b, int c) {
	if(a>b && a>c) {
		System.out.println("A is Largest number");
	}
	else {
		if(b>a && b>c) {
			System.out.println("B is Largest number");
		}
		else {
			System.out.println("C is Largest number");
		}
	}
	
}
	public static void main(String[] args) {
		
		Largestnum obj = new Largestnum();
		obj.largestofThree(40,30,80);

	}

}
