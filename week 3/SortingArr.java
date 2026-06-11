import java.util.Scanner;

public class SortingArr {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[4];

        System.out.print("Enter 4 numbers: ");

        for (int i = 0; i < 4; i++) {
            arr[i] = sc.nextInt();
        }

        sc.close(); 

        SrtArray(arr);

        System.out.println("Sorted Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    public static void SrtArray(int arr[]) {
        int temp;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) { 
                if (arr[i] > arr[j]) { 
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
}
