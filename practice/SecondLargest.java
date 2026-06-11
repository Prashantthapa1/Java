
// second largest number:
public class SecondLargest{
  public static void main(String [] args){
	SecondLargest sl = new SecondLargest();

	int arra[] = {1, 4, 23, 56, 3};
	int secondLargest = sl.findSecondLarg(arra);	
	System.out.println("second largest number is " + secondLargest);

  }

 public int findSecondLarg(int[] arr){

	int largest = Integer.MIN_VALUE;
	int sl = Integer.MIN_VALUE;
	
	if (arr == null || arr.length < 2) {
		System.out.println("please provide valid array");
	}

	for (int num : arr) {
		if (num > largest ) {
		  sl = largest;
		  largest = num;
		} else if (num > sl && num != largest) {
		  sl = num;
		}
	}
	  if (sl == Integer.MIN_VALUE){
	    throw new IllegalArgumentException("No second largest number is found!");
	  }
	

  return sl;
 }

}
