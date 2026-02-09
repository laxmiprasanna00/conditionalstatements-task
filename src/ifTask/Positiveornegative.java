package ifTask;

public class Positiveornegative {
	int num;
	public String checkNumber(int num) {
		if(num>0) {
			return "positive";
		}
		if(num<0) {
			return "negative";
		}
		return "zero";
	}

	public static void main(String[] args) {
		Positiveornegative obj = new Positiveornegative();
		System.out.println("check -5 :"+obj.checkNumber(-5));

	}

}
