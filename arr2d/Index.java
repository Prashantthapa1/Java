
import java.util.Iterator;
import java.util.ArrayList;

class Customer{

  Integer customerId;
  String name, email, address;

  Customer(Integer customerId, String name, String email, String address) {
    this.customerId =  customerId;
    this.name = name ;
    this.email =  email;
    this.address =  address;
  }

  //@Override
  //public String toString(){
    //          return "Customer ID: " + customerId + ", Name: " + name + ", Email: " + email + ", Address: " + address;
  //}
}

public class Index{

   public static void main(String[] args) {

    ArrayList<Customer> ar = new ArrayList<>();
    Customer c1 = new Customer(1, "a", "a.com", "ktm🤔👀");
    Customer c2 = new Customer(2, "b", "b.com🤣😎", "bktpur");
    Customer c3 = new Customer(3, "c", "c.com", "llpur");
    Customer c4 = new Customer(4, "d", "d.com", "pkpur");
    
    ar.add(c1);
    ar.add(c2);
    ar.add(c3);
    ar.add(c4);

   //Iterator<Customer> itr = ar.iterator();

    //while(iterator.hasNext()){
	//System.out.println(iterator.next() + " ");
    //}

 /* while(itr.hasNext()){
    Customer c = itr.next();
    System.out.println("Customer ID: " + c.customerId + ", Name: " + c.name + 
                               ", Email: " + c.email + ", Address: " + c.address);
  }*/

  for (int i = 0; i < ar.size(); i++){
    Customer c = ar.get(i);
    System.out.println("Customer ID: " + c.customerId + ", Name: " + c.name + 
                               ", Email: " + c.email + ", Address: " + c.address);
  }

  }
}

