package ifelsetask;
import java.util.*;

public class Eligibilityvote {
int age;
public void checkEligibility(int age) {
	
	if(age >=18) {
		System.out.println("Eligible to Vote");
	}
	else {
		System.out.println("Not Eligible to Vote");
	}
}

	public static void main(String[] args) {
		Eligibilityvote obj = new Eligibilityvote();
		Scanner in = new Scanner(System.in);
		System.out.println("please enter your age : ");
		obj.age = in.nextInt();
		
		obj.checkEligibility(obj.age);
		

	}

}
