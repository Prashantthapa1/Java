// WAJP to accept the applicant from the keyboard then display their short name. 
//example: Prashant Thapa output: PT

import java.util.Scanner;

public class ShortName {

	public static void main (String [] args ) {
		Scanner sc = new Scanner(System.in);

		 /*System.out.println("Enter the number of names: ");
		int n = sc.nextInt();
		sc.nextLine();

		String[] name = new String[n];
		*/
		
		System.out.println("Enter name: ");
		String name = sc.nextLine().trim();
		name.toUpperCase();

		String shortName = "" + name.charAt(0);

		for (int i = 0; i < name.length(); i++ ) {
			char ch = name.charAt(i);
			if (ch == ' ') {
				shortName = shortName + name.charAt(i+1);
				sc.close();
			}
		}
	}

}