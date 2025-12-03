import java.util.Scanner;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner key = new Scanner(System.in);
		
		System.out.println("Enter a sentence:");
		
		String sentence = key.nextLine();
		
		int len = sentence.length();
		
		//concatenation operator +
		System.out.println("The length of the sentence is:"+len);
		
		int position = sentence.indexOf('t');
		
		System.out.println("The position of the character:"+position);
		
		char letter = sentence.charAt(7);
		
		System.out.println("The character at position 4 is:"+letter);
		
		String subl = sentence.substring(0,5);
		
		System.out.println("Substring1:"+subl);
		
		String sub2 = sentence.substring(6);
		
		System.out.println("Substring2:"+sub2);
	}

}
