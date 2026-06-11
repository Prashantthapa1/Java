
import java.util.Scanner;

public class VowNdCons{

public static void main(String[] args) {

	Scanner sc = new Scanner(System.in);

	System.out.print("word is : ");	
	String word = sc.nextLine().trim();
	char[] ch = word.toCharArray();

	int vowels = 0;
	int consonants = 0;

	for (char letter : ch){
	  if (Character.isLetter(letter)){
		if("aeiou".indexOf(letter) != -1){
			vowels++;
		} else{
		   	consonants++;
		}
	  }
	}
	
	System.out.println("Vowels: " + vowels+ " Consonants: " + consonants);
}
}