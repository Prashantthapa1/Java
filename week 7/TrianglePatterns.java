
class Pattern{

 public static void display1(){
    for (int i = 1; i < 6; i++){
	for (int j = 6-i; j > 0; j--){
	  System.out.print(j + " ");
	}
    System.out.println();
    }
 }

 public static void display2(){
    for (int i = 1; i < 6; i++){
	for (int j = i; j < 6; j++){
	  System.out.print(j + " ");
	}
    System.out.println();
    }
 }
}

public class TrianglePatterns{

  public static void main(String[] args){
	Pattern.display1();
	 System.out.println();
	Pattern.display2();
  }
}