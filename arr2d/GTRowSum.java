package javatut;

import java.util.Scanner;
import java.util.ArrayList;

public class GTRowSum {
    public static ArrayList<Integer> findFirstGreater(int[][] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        
        // For each row
        for (int i = 0; i < arr.length; i++) {
            boolean found = false;
            // Check each element in the row
            for (int j = 0; j < arr[i].length; j++) {
                int restSum = 0;
                // Calculate sum of all other elements in row
                for (int k = 0; k < arr[i].length; k++) {
                    if (k != j) {
                        restSum += arr[i][k];
                    }
                }
                // If current element is greater than sum of rest
                if (arr[i][j] > restSum) {
                    result.add(arr[i][j]);
                    found = true;
                    break;  // Move to next row once we find the first one
                }
            }
            if (!found) {
                result.add(-1);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        // Your input code - works great!
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter any 3 numbers for row " + (i + 1) + ": ");
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        sc.nextLine();  // Clear buffer

        // Print input array
        System.out.println("Input array:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        // Get and print results
        ArrayList<Integer> result = findFirstGreater(arr);
        System.out.println("Result: " + result);

        sc.close();
    }
}