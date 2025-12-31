package String.java;
import java.util.Scanner;


public class vowelscount {
	public static void main(String args[]) {
		Scanner sc=new Scanner (System.in);
		System.out.println("give your input");
		String str= sc.nextLine();

		  str = str.toLowerCase(); 

		     int vowels = 0;
		     int consonants = 0;

		     for (int i = 0; i < str.length(); i++) {
		            char ch = str.charAt(i);
		          
         if (ch == 'a' || ch == 'e' || ch == 'i' || 
	                    ch == 'o' || ch == 'u') {
	                    vowels++;
		                } else {
		                    consonants++;
		                }
		            }
		        

	        System.out.println("Vowels count: " + vowels);
		        System.out.println("Consonants count: " + consonants);
	}
	
}	

		
		
	


