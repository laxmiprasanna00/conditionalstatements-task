package ifTask;

public class Vote {
	int age;
	public boolean canVote(int age) {
		if(age>=18) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		
		Vote obj = new Vote();
		System.out.println("can vote (Age 20)? " +obj.canVote(20));

	}

}
