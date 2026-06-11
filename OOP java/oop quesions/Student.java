
/* write a java program to create a Student class with attributes
 name, rollNumber, and grade. 
Add a method displayDetails() to print student information. 
Create an object of the student class and call the method. */

public class Student{

	public String name;
	public int rollNumber;
	public String grade;

	Student (String name, int rollNumber, String grade) {
	  this.name = name;
	  this.rollNumber = rollNumber;
	  this.grade = grade;
	}

public static void main(String [] args) {
	
	Student st1 = new Student("Prashant", 4, "A");
	Student st2 = new Student("ram", 5, "A+");

	st1.displayDetails();
	st2.displayDetails();
}

  public void displayDetails(){
	System.out.println("{Student name: " + name + 
			", roll number: "+ rollNumber+
			", grade: " + grade +" }");
  }
}