import java.util.Scanner;

public class VolumeodaRightCylinder {

	public static final double PI = 3.14;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner key = new Scanner(System.in);
		
		System.out.println("Enter the radius (in inches) of the cylinder:");
		
		double radius = key.nextDouble();
		
		System.out.println("Enter the height (in inches) of the cylinder:");
		
		double height = key.nextDouble();
		
		//PI * r2 * h 
		
		double volume = PI * radius * radius * height;
		
		System.out.println("Volume = "+volume+" cubic inches");
		
		
		

	}

}
