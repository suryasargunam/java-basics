package input.java;

import java.util.Scanner;

public class First {
	public static void main (String args[]) {
		Scanner sc =new Scanner(System.in);
		
	System.out.println("name of the customer");
	String a= sc.nextLine();
	
	sc.close();
	String b ="surya";
	
if(a.equals(b))
{
	System.out.println(" eligible");
}
else
{
	System.out.println("disagree");
}
	
		
		
	
		
	}

}
