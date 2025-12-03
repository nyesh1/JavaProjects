import java.util.Scanner;
public class YeshStockTransition {

	public static void main(String[] args) {
		
		Scanner key = new Scanner(System.in);
		
		
		
		System.out.println("Hello! Enter the price paid for a single share in Pelican Corp.");

		double share = key.nextDouble();
		
		System.out.println("Next, enter how many shares of Pelican Corp. purchased");
		
		int amount = key.nextInt();
		
		if(amount >0) {
		
			System.out.println("Alright, let's continue!");
	}

		else {
			System.out.println("If you're broke, just say that :(");
			System.exit(0);
		}
		
		double totals = share * amount;
		
		System.out.println("Total cost for all shares purchased: "+"$"+totals);
		
		double commission = totals * 0.02;
		
		System.out.println("Total amount of commission to be paid to the stockbroker: "+"$"+commission);
		
		System.out.println();
		
		System.out.println("Enter the sale price of 1 share of Pelican Corp.");
		
		double sales = key.nextDouble();
		
		System.out.println("Enter the number of Pelican Corp. shares you want to sell");
		
		double amount2 = key.nextDouble();
		
		if(amount2 >0) {
			
			System.out.println();
	}

		else {
			System.out.println("Uh, why are you here?");
			System.exit(0);
		}
		
		
		if(amount2 >amount) {
			System.out.println("You cannont sell more stock than you own! Exiting application!");
			
			System.exit(0);
		}
		
		
		double totals2 = sales * amount2;
		
		System.out.println("Total sales amount: "+"$"+totals2);
		
		double commission2 = totals2 * 0.02;
		
		System.out.println("Total amount of commission to be paid to the stockbroker: "+"$"+commission2);
		
		System.out.println();
		
		double finalz = totals2 - totals - commission - commission2;
		
		if(finalz >=0) {
			
			System.out.println("User made a profit of: "+"$"+finalz);
			
		}
		else {
			System.out.println("User made a loss of: "+"$"+finalz);
		}
		
		System.out.println();
		
		System.out.println("Thanks for using the application, and have a great rest of your day!");
}}
