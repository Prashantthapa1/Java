
import java.util.Scanner;

public class Reverse{
Scanner sc = new Scanner(System.in);

public static void main(String[] args){
	Reverse rev = new Reverse();

	String reversedWord = rev.revString();
	System.out.println("reversed word: " + reversedWord);
}

	public String revString() {
		System.out.print("Enter a word to reverse: ");
	 	String word = sc.nextLine();

		char[] arr = word.toCharArray();
		
		for(int i = 0; i < arr.length / 2; i++ ) {
		  for (int j = arr.length - 1 - i; j > i; j--) {
			char temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			break;
		   }
		}

		return new String(arr);
	}

}