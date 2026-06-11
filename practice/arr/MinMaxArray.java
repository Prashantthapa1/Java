import java.util.Arrays;

class MinMaxArray{
    public static void main(String[] args) {

        MinMaxArray mma = new MinMaxArray();

        int[] arr = {5, 6, 2, 4, 8, 7, 1, 3};
        int[] outputarr = mma.sortedArray(arr);
        System.out.println("sorted array is: "+ Arrays.toString(outputarr));

	int[] resultarr = mma.minmax(outputarr);
	System.out.println("MinMax array is: "+ Arrays.toString(resultarr));	
    }

    public int[] sortedArray(int[] arr){

        int[] sortedArr = new int[arr.length];
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) { // Swapping if arr[i] is greater than arr[j]
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            sortedArr[i] = arr[i];
        }
        return sortedArr;
    }

  public int[] minmax(int[] arr) {
	
	int[] tempo = new int[arr.length];
	int left = 0, right = arr.length -1;
	boolean pickMax = true;

	for (int i = 0; i < arr.length; i++){
	 tempo[i] = pickMax ? arr[right--] : arr[left++];
	pickMax = !pickMax;
	}

  return tempo;
  }
}