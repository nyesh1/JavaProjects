import java.util.Scanner;

public class WhatForLunch {

	public static void main(String[] args)    {
		
	//Scanner - package to read input from the keyboard
		//single line comment
		
		/*sasdasdasdasd
		 * asdasd
		 * asdasdas 
		 */
		
		
		
		Scanner key = new Scanner(System.in);
				
		// = assignment operator
	
		System.out.print("This is my first Java program!");
		
		System.out.println("JAVA is ASDASDASD!!!!");
		
		System.out.println("WHat's fpr lunch today? JASDASD:");
		
		//variable name
		
		String entree = key.nextLine();
		
		System.out.println("Entree:" +entree);
		
		System.out.println("Enter side and drink");	
		
		String side = key.nextLine();
		
		String drink = key.next();
		
		System.out.println("Side: "+side );
		
		System.out.println("Drink: "+drink);
		
		System.out.println("Do you like ice cream? Enter \"true\" or \"false\": ");
		
		boolean answer = key.nextBoolean();
		
		System.out.println(answer);
		
		System.out.println("What is your favourite fruit?");
		
		key.nextLine();
		
		String fruit = key.nextLine();
		
		System.out.println("How many "+fruit+" do you want?");
		
		int count = key.nextInt();
		
		System.out.println("Please give the user "+count+" "+fruit);
		
	}

}
