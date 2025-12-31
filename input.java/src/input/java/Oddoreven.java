package input.java;
import java.util.Scanner;

public class Oddoreven {
	public static void main (String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number");
		
		int a= sc.nextInt();
		if((a|1)>a) 
			System.out.println("even");
		else
			System.out.println("odd");
		
	}
}
