import java.util.Scanner;

public class Factorial{
public static void main(String[] args) {

	Scanner sc = new Scanner(System.in);
	Factorial f = new Factorial();

	System.out.print("Enter a num to find factorial: ");
	int n = sc.nextInt();
	sc.nextLine();

	int result = f.factorial(n);
	System.out.println("factorial of " + n + " is " + result);
}

  public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

}