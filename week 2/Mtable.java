public class Mtable {
	
	public static void main(String []args) {
	  Mtable table = new Mtable();
	  int n = 5;
	   table.MultiplicationTable(n);
	  
	}

	public void MultiplicationTable(int n) {
	  for (int i = 1; i<=10; i++ ) {
		System.out.println(n + "*" + i + "=" + n * i);
	   }
	}
}