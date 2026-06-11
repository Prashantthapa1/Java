// create an arraylist collection of city names, and  at least two city names to the collection,
// and use a for loop to traverse through
// the list to obtain the concatenation of all the city names in the collection. 

import java.util.ArrayList;

public class CityNames{

  public static void main(String [] args){
    ArrayList<String> cn = new ArrayList<>();
    cn.add("kathMandu");
    cn.add("BhakTapur");
 
    String allCity = " ";

    for (int i = 0; i < cn.size(); i++){
      allCity += cn.get(i);

      if(i < cn.size() - 1){
   	allCity += " ";
      }
    }
     System.out.println(allCity);
  
  }
}