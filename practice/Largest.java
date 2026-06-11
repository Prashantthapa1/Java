
import java.util.Scanner;

public class Largest{

Scanner sc = new Scanner(System.in);

public static void main(String[] args) {

	Scanner sc = new Scanner(System.in);

	int arr[] = new int[3];
	System.out.print("Enter 3 numbers: " );
	
	for (int i = 0; i < arr.length; i++) {
		arr[i] = sc.nextInt();
	}
	sc.close();

	int largest = arr[0];

	for (int i = 0; i < arr.length; i++) {
		if(arr[i] > largest){  
			largest = arr[i];	
		}
	}
	System.out.println("The largest number is " + largest);

	
}
}