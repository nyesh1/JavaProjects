import java.util.Scanner;

public class velocity {

	public static final double AC = 9.8;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner key = new Scanner(System.in);
		
		System.out.println("Enter the u (initial velocity in m/s) of the ball");
		
		double u = key.nextDouble();
		
		System.out.println("Enter the time taken (in seconds) of the ball:");
		
		double time = key.nextDouble();
		
		
		double velocity = AC * time + u;
		
		double distance = u * time + AC * (0.5*(Math.pow(time, 2)));
		
		System.out.println("velocity = "+velocity+" meters a second");
		
		System.out.println("distance = "+distance+" meters");
		
		//Noah Yesh 
		
		
		
		
		

	}

}