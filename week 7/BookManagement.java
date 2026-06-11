
import java.util.Scanner;
import java.util.ArrayList;

public class BookManagement {

    Scanner sc = new Scanner(System.in);
    ArrayList<Book> bookInfo = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookManagement bm = new BookManagement();

        while (true) {
            System.out.println("\nbook information: ");
            System.out.println("Enter 1 to add book: ");
            System.out.println("Enter 2 to display books: ");
            System.out.println("Enter 3 to remove book: ");
            System.out.println("Enter 4 to search book: ");
            System.out.println("Enter 5 to exit the system: ");
	    System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    bm.addBooks();
                    break;

                case 2:
                    bm.displayBooks();
                    break;

                case 3:
                    bm.removeBook();
                    break;

                case 4:
                    bm.searchBook();
                    break;

                case 5:
                    System.out.print("exiting...");
                    return;

                default:
                    System.out.println("Please enter valid number.");
            }
        }

    }

    public void addBooks() {
        System.out.print("Enter a book name: ");
        String bookName = sc.nextLine();

        System.out.print("Enter book Id: ");
        int bookId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter author name:  ");
        String author = sc.nextLine();

        System.out.print("Enter publication name:  ");
        String publication = sc.nextLine();

        System.out.print("Enter price of the book: ");
        double price = sc.nextDouble();
        sc.nextLine();

        bookInfo.add(new Book(bookId, bookName, author, publication, price));
 	System.out.println();
    }

    public void displayBooks() {
     System.out.println("books info: ");
        if (bookInfo.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book book : bookInfo) {
                System.out.println(book);
		System.out.println("\n");
            }
        }
	System.out.println("\n");
    }
    
    public void removeBook() {
        System.out.print("Enter book ID: ");
	int bookId = sc.nextInt();
	sc.nextLine();

	for (Book book : bookInfo){
	 if(book.getBookId() == bookId){
	   bookInfo.remove(book);
	   System.out.print("Book with id " + bookId + " removed successfully.");
	   break;
	 } else{
	    System.out.println("Book Id not found!");
  	 }
     	}
    }
    
    public void searchBook(){
       System.out.print("Enter book ID: ");
	int bookId = sc.nextInt();
	sc.nextLine();

	for (Book book : bookInfo){
	 if(book.getBookId() == bookId){
	   System.out.println("searched book: \n" + book);
	 } else{
	   System.out.println("Book Id not found! ");
	 }
	}
    }

}

class Book{

    int bookId;
    String bookName;
    String author;
    String publication;
    double price;

    Book(int bookId,String bookName,String author,String publication,double price){
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.publication = publication;
        this.price = price;
    }

    public int getBookId() {
        return bookId;
    }

   @Override
   public String toString() {
 	return "Book ID: " + bookId + "\nBook Name" + bookName + "\nauthor " + author + "\npublication " + publication + "\nprice " + price;
   }
}
