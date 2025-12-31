package input.java;
import java.util.Scanner;
public class Armstrong {
	public static void main(String args[]) {
		Scanner sc =new Scanner (System.in);
		System.out.println("enter the number bro");
		int originalnum = sc.nextInt();
		int temp=originalnum;
		int sum=0;
		
//		loop
		while(temp>0) {
			int digit= temp%10;
			sum= sum+digit*digit*digit;
			temp=temp/10;}
		
			System.out.println(sum);
			
			
			
			if(sum==originalnum)
			System.out.println("the number is armstrong");
			else
				System.out.println("the number is not armstrong");
			
		}
		
		
	
	}


