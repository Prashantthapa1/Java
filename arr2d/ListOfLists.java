import java.util.ArrayList;

public class ListOfLists{
  public static void main (String[] args){

    ArrayList<ArrayList<Integer>> grid = new ArrayList<>();

    ArrayList<Integer> row1 = new ArrayList<>();
    row1.add(3);
    row1.add(4);
    row1.add(5);
   
    ArrayList<Integer> row2 = new ArrayList<>();
    row2.add(1);
    row2.add(2);
    row2.add(3);
    row2.add(4);
    
    grid.add(row1);
    grid.add(row2);

   System.out.println(grid.get(1).get(3));

    for (int i = 0; i < grid.size(); i++ ) {
	System.out.println("Row " + i + " : " + grid.get(i));
    }


  }
}