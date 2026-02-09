package ifelsetask;

public class VowelorConsonant {
	char ch;
	public void vowelorConsonant(char ch) {
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				System.out.println("Given alphabet is vowel");		
		}
		else {
			System.out.println("Given alphabet is consonant");		

		}
	}

	public static void main(String[] args) {
		VowelorConsonant obj = new VowelorConsonant();
		obj.vowelorConsonant('I');
	}

}
