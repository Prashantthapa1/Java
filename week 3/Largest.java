import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        int arr[] = new int[3]; 
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter any 3 numbers: ");

        for (int i = 0; i < 4; i++) {
            arr[i] = scanner.nextInt();
        }

        int largestNum = new Largest().findLargest(arr);
        System.out.println("Largest number is " + largestNum);
        
        scanner.close(); 
    }

    public int findLargest(int arr[]) {
        int largest = arr[0];

        for (int i : arr) {
            if (largest < i) {
                largest = i;
            }
        }
        return largest;
    }

}
