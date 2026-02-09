package ifelsetask;
import java.util.*;

public class Divisibilitycheck {
	int num;
	public void divisible(int num) {
		if((num%5==0)&&(num%11==0)) {
			System.out.println("Given number is divisibe by both 5 and 11");
		}
		else
		{
			System.out.println("Given number is Not divisibe by both 5 and 11");
		}
	}

	public static void main(String[] args) {
		Divisibilitycheck obj = new Divisibilitycheck();
		Scanner in = new Scanner(System.in);
		System.out.println("Please enter a num : ");
		obj.num =in.nextInt();
		obj.divisible(obj.num);

	}

}
