package ifTask;

public class Evenorodd {
	int num;
	public boolean isEven(int num) {
		if(num % 2==0) {
		return true ;
		}
		return false ;	
		
	}

	public static void main(String[] args) {
		Evenorodd obj=new Evenorodd();
		System.out.println("Is 10 even? "+obj.isEven(10));
		
	}

}
