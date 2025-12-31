package input.java;
import java.util.Scanner;

public class Primenum{
	public static void main(String args[]) {
		boolean isprime= true;
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the number");
		int num = sc.nextInt();
		
		for (int i=2;i<num;i++)
		if(num % i ==0);
		isprime=false;
		
		if(num<1 && isprime)
		System.out.println("the num is not prime ");
		else
			System.out.println("the num is prime");
		
	}
	
}