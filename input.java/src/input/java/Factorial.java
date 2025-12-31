package input.java;
import java.util.Scanner;

public class Factorial {
	public static void main(String[]args) {
		Scanner scan= new Scanner (System.in);
		System.out.println("enter the number");
		int num= scan. nextInt();
		int result=1;
		
		if(num<1) {
			System.out.println(" the numnber factorial not defined");
		}
		
		for(int i=1;i<=num;i++) {
			result= result*i;
		}
		
	System.out.println("the factorial of  " + num +"is "
					+result);
	
		
		
	}

}




