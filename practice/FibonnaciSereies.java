
import java.util.Scanner;

public class FibonnaciSereies{
public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter a number to find it's fibonnaci series: ");
	int num = sc.nextInt();
	sc.close();

	fiboSeries(num);

	

} 
   public static void fiboSeries(int num){
	int first = 0, second = 1;
	System.out.print("fibonnaci series: ");
	for (int i = 0; i < num; i++) {
		System.out.print(first + " " );
		int next = first + second;
		first = second; 
		second = next;
	}
  }

}