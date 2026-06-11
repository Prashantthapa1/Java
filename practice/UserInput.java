//Write a Java program that asks the user for their name, age,
// and city, then prints them in a sentence.

import java.util.Scanner;

public class UserInput{

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		System.out.print("Enter your name: ");
		String name = sc.nextLine();

		System.out.print("Enter your age: ");
		int age = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter your city: ");
		String city = sc.nextLine();

		System.out.print("Hello " + name +"! You are " + age + " years old and lives in " + city + ".");

	}

}