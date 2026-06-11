import java.util.Scanner;

public class EvenOrOdd{

 public static void main(String[] args){

	Scanner sc  = new Scanner(System.in);
	EvenOrOdd eod = new EvenOrOdd();

	System.out.print("Enter number of elements: ");
	int n = sc.nextInt();
	int[] numbers = new int[n];

	System.out.print("Enter " + n + " numbers of elements: ");
	for (int i = 0; i<n; i++){
	  numbers[i] = sc.nextInt();
	}

	eod.checkEven(numbers);
	eod.checkOdd(numbers);
	
 }
 
 public void checkEven(int[] nums){
	System.out.print("Even: ");
	for (int num : nums){
	 if (num % 2 == 0) {
	   System.out.print(num + " ");
	 }
	}
  System.out.println();
 }


 public void checkOdd(int[] nums) {
	System.out.print("Odd: ");
	for (int num : nums){
	 if (num % 2 != 0) {
	   System.out.print(num + " ");
	 }
	}
 System.out.println();
 }


}
