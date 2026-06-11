//A number is a palindrome if it reads the same forward and backward.

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        sc.close();

	int[] digitsArray = getDigitArray(number);
	
	if (isPalindrome(digitsArray)){
		System.out.print("The number " + number + " is a palindrome.");
	} else{ 
		System.out.print("The number " + number + " is not a palindrome.");
	}
 }

   public static int[] getDigitArray(int num){

	String str = Integer.toString(num);
	int[] digitsArray = new int[str.length()];

	for (int i = 0; i < str.length(); i++){
		digitsArray[i] = str.charAt(i) - '0';

	}
	
	return digitsArray;
  }

   public static boolean isPalindrome(int[] arr){
	int left = 0, right = arr.length - 1;

	while( left < right) {
		if (arr[left] != arr[right]) {
			return false;
		}
	left++;
	right--;
	}
	return true;
  }

}
