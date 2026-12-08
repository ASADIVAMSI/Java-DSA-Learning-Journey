package P04_Strings;

import java.util.Scanner;

public class VowelOrConsonant {
	public static void main(String[] args) {
		
		Scanner scn = new Scanner(System.in);
		
		// Read character from user
		System.out.print("Enter a Character : ");
		
		char ch = scn.next().charAt(0);
		
		// Convert character into lowercase
		ch = Character.toLowerCase(ch);
		 
		// Check whether character is an alphabet
		if(ch >= 'a' && ch <='z') {
			
			// Check vowel or consonant
			if( ch == 'a' || ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u') {
				System.out.println("Vowel");
			}else {
				System.out.println("Consonant");
			}
			
		}else {
			System.out.println("Invalid character");
		}
	}

}
