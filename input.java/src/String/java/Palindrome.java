package String.java;
import java.util.Scanner;
public class Palindrome {
	public static void main ( String args[]) {
		Scanner sc= new Scanner (System.in);
				System.out.println("enter the string buddy");
				String str= sc.nextLine();
				String reverse= "";
				
				for(int i=str.length()-1;i>=0;i--) {
					reverse= reverse+ str.charAt(i);
				}
				{
				System.out.println(reverse);
				}
				
			if (reverse. equals(str)) {
				System.out.println("yes its palindrome");
			}
			else {
				System.out.println("not a palindrome");
				}
		
	}
	

}
