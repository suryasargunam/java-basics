package input.java;
import java.util.Scanner;

public class Fibonacci {
	public static void main (String[]args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		int num1=0;
		int num2=1;
		for(int i=3;i<=num;i++) {
			int num3 =num1+num2;
			num1=num2;
			num2= num3;
			
			
		System.out.print(num3);}
	
		
	
	}

}
