// program to return true for even and false for odd.
public class IsEven {

	public static void main(String []args) {
	  IsEven isEven = new IsEven();
	   int n = 4;
	  boolean output = isEven.evenOrNot(n);
	  System.out.println("Number " + n + " is even? " + output);
	}

	public boolean evenOrNot(int n) {
	  if (n % 2 == 0) {
	     return true;
	   }else {
	     return false;
	    }
	}
}