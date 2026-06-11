
import java.util.Scanner;
public class Calc{

  public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

	Calc output = new Calc();
	
	System.out.print("Enter first num: ");
	double num1 = sc.nextInt();
	sc.nextLine();

	System.out.print("Enter second num: ");
	double num2 = sc.nextInt();
	sc.nextLine();

	System.out.print("Enter operation(+, -, *, /): ");
	char operation = sc.next().charAt(0);

	double result = 0.0;

	switch(operation) {
		case '+':
		  result = output.add(num1, num2);
		  break;

		case '-':
		  result = output.subtract(num1, num2);
		  break;

		case '*':
		  result = output.multiply(num1, num2);
		  break;

		case '/':
		  result = output.divide(num1, num2);
		  break;
		default:
		  System.out.println("Invalid operation");

	sc.close();

	}

	System.out.println("result = " + result);


  }

	public double add(double a, double b) {
  		return a + b;	
	}

	public double subtract(double a, double b) {
  		return a - b;	
	}

	public double multiply(double a, double b) {
  		return a * b;	
	}

	public double divide(double a, double b) {
		if (b == 0) {
			System.out.println("invalid! division by zero. ");
		}
  		return a / b;	
	}
	


}