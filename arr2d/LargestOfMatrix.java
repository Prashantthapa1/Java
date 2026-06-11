
// Write a java program to find the greatest of the 2* 2 matrix.

import java.util.Scanner;

public class LargestOfMatrix{
  public static void main(String[] args){

  Scanner sc = new Scanner(System.in);
  int[][] num = new int[2][2];

  for (int i = 0; i < 2; i++){
    System.out.print("Enter any two elements, for " + (i + 1) + " row:");
    for (int j = 0; j<2; j++){
      num[i][j] = sc.nextInt();
     }
  }
  sc.nextLine();

   int largest = 0;
  for (int i = 0; i < 2; i++){
    for (int j = 0; j<2; j++){
	if(largest<num[i][j]){
	   largest = num[i][j];
        }
     }
   }
   System.out.println("The largest number is " + largest);
   sc.close();
  }
}
