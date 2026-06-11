
import java.util.Scanner;

public class ChechPrime{


public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	ChechPrime cp = new ChechPrime();
	

	System.out.print("Enter a number to check either prime or not: ");
	int num = sc.nextInt();
	sc.nextLine();

	cp.isPrime(num);

}

	public void isPrime(int num){
		int count = 0;
		if (num == 1){
			System.out.println("not prime.");
		}
		for (int i = 1; i < 11; i ++ ) {
			if (num % i == 0 ) {
				count++;
			}
		}
		if (count < 3) {
			System.out.println("The number is prime. ");
		} else{
			System.out.println("The number is not prime. ");
		}
		
	}
}