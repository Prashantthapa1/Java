
import java.util.ArrayList;

class Product{

 int productId;
 String productName;
 double price;

 Product(int productId, String productName, double price){
   this.productId = productId;
   this.productName = productName;
   this.price = price;
 }

 @Override
 public String toString(){
    return "productId: " + productId + "\nproductName: " + productName + "\nprice: " + price;
 }
}

class Store{
 ArrayList<Product> prd = new ArrayList<>();

  public void addProduct(int productId, String productName, double price){
	prd.add(new Product(productId, productName, price));
  }

  public void displayProducts(){
	if(prd.isEmpty()){
	  System.out.println("No products available.");
	} else {
	  for (Product product : prd){
	    System.out.println(product);
 	  }
  	}
  }
}

public class ProductStorage{
 public static void main(String[] args){

   Store store = new Store();

   store.addProduct(1, "apple", 50.5);
   store.addProduct(2, "banana", 5000.5);  
   store.addProduct(3, "orange", 505.5);   

   store.displayProducts();
 }
}






