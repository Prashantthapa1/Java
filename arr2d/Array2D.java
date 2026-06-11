
public class Array2D{

 public static void main(String[] args){
   
    int[][] grind = new int[3][2];

    int num = 1; 
    for (int i = 0; i<3; i++){
      for (int j = 0; j<2; j++){
	grind[i][j] = num;
	num++;
      }
      System.out.println();
    }

    for (int i = 0; i<3; i++){
      for (int j = 0; j<2; j++){
	 System.out.print(grind[i][j] + " "); 
       }
        System.out.println();
    }

 }
}