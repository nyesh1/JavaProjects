import java.util.Scanner;

// Noah Yesh

// needed to be able to use scanner utility

public class QuestionsNoahYesh {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner key = new Scanner(System.in);
		
		// used to read input given by user
		
		System.out.println("Hello! Please enter your first and last name!");
		
		String Name = key.nextLine();
		
		//Holds user input into variable (for example, this variable's name is "Name", defined from the first question).
		
		System.out.println("Enter your age next (in years), "+Name+"," +" please and thank you!");
		
		//question being asked; outputed by println, along with variable (in this line, the variable is Name, defined from the first quesiton)

		double Age = key.nextDouble();
		
		key.nextLine();
		
		System.out.println(Age+", nice!");
		
		System.out.println("Next, enter your Phone Number (NO dashes :)");
		
		String Phone = key.nextLine();
		
		String sub1 = Phone.substring(0,3);
		
		String sub2 = Phone.substring(3,6);
		
		String sub3 = Phone.substring(6,10);
		
		System.out.println("("+sub1+")"+"-"+sub2+"-"+sub3+". Thanks for that!");
		
		System.out.println("Lets have some more fun! Enter your Major next!");
		
		String Major = key.nextLine();
		
		System.out.println("What year of school are you?");
		
		String Year = key.nextLine();
		
		System.out.println("A "+Year +" going into "+Major+ ", sweet!");
		
		System.out.println("Next Question! What is the date today (using the format: mm/dd/yyyy)?");

		String Date = key.nextLine();
		
		String sub4 = Date.substring(0,2);
		
		String sub5 = Date.substring(3,5);
		
		String sub6 = Date.substring(6);
		
		System.out.println("So the date is: "+ sub5+"/"+sub4+"/"+sub6);
		
		System.out.println("Next we have some more fun questions! What is your favorite color?");
		
		String Color = key.nextLine();
		
		System.out.println("Ew, "+ Color+"? You're weird! How about your favorite vacation spot?");

		String Vaca = key.nextLine();
		
		System.out.println("Last but not least, what is your favorite hobby?");

		String hobby = key.nextLine();
		
		double BiYear = (2025-Age);
		
		double BiiYear = (2024-Age);
		// simple algorithm to calculate birth year; 2 different formulas based upon if their birthday has already passed, or not
		System.out.println("So, uh, your birth year is "+ BiYear+ " or "+ BiiYear+", right "+ Name+"?" );
		
		String Answer = key.nextLine();
		
		System.out.println("Uh, anyways, check out this sick intro I made.");
		
		System.out.println("What's up " +Name+"! You were born in "+BiYear+ " or "+BiiYear+" and love your hobby, "+hobby+"!");	
		System.out.println("Your favorite color is "+Color+", and your major and UofSC is "+Major+"!");
		System.out.println("You can be connected to through your phone number:");
		System.out.println("("+sub1+")"+"-"+sub2+"-"+sub3+"");
		System.out.println("You also have traveled to "+Vaca+" which is awesome, and are a "+Year+" at UofSC!");
		System.out.println("Here is your official welcome to the Gamecock family! Congrats!");
		System.out.println("Date: "+ sub5+"/"+sub4+"/"+sub6);
		System.out.println("Have a great rest of your day!");
		
		
	}

}