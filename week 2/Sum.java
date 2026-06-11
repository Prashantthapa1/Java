

public class Sum {

	public static void main(String []args) {
		Sum sum = new Sum();
		int output = sum.sumOfNum(4, 6);
		System.out.println(" Sum of numbers is " + output);
  	}

   public int sumOfNum(int a, int b) {
	return a + b;
    }
}