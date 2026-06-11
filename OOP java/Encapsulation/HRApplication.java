
// WAJP with a class Employee and private fields: id, name, and salary. Implemenet
// getter and setter methods for these fields. 
// create another class Manageer which extends the Employee, Manager class has the departement field, ask the user to input the values of Manager
// (i.e id, name and salary). Write the mehtod to display the details of manager. 
// Write another class HRApplication with main method.

import java.util.Scanner;

class Employee{
 private int id;
 private String name;
 private double salary;
 
  /*Employee(int id, String name, double salary){
	this.id = id;
	this.name = name;
	this.salary = salary;
  } */

	//setter method
  public void setId(int id){
   this.id = id;
  }
 
  public void setName(String name){
   this.name = name;
  }

  public void setSalary(double salary){
   this.salary = salary;
  }

	//getter method
 public int getId(){
  return id;
 }

 public String getName(){
  return name;
 }

  public double getSalary(){
   return salary;
  }
}


class Manager extends Employee{
   private String department;
	
  public void setDepartment (String department) {
   this.department  =  department;	
  }

  public String getDepartment(){
    return department;
  }

   public void displayInfo() {
	System.out.println("Manager Details is given below: ");
	System.out.println("id: " + getId() + "\n" + 
			   "Name: " + getName() + "\n" +
			   "Salary: " + getSalary() + "\n" +
			   "Department: " +getDepartment() );
   }
}

class HRApplication {

  public static void main(String[] args) {
	Manager mg = new Manager();
	Scanner sc = new Scanner(System.in);

	System.out.println("Enter Manager details: ");
	System.out.print("Name: ");
	mg.setName(sc.nextLine());

	System.out.print("Id: " );
	mg.setId(sc.nextInt());
	sc.nextLine();

	System.out.print("Salary: ");
	mg.setSalary(sc.nextDouble());
	sc.nextLine();
	
	System.out.print("Department: ");
	mg.setDepartment(sc.nextLine());
	
	mg.displayInfo();

	sc.close();

  }
}