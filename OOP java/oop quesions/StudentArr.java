
// WAJP to store multiple Student objects in an array and display their
// details. ask the students details from the user.

import java.util.Scanner;

class StudentArr{

  String name;
  int rollNum;
  String grade;

  StudentArr( String name, int rollNum, String grade){
	this.name = name;
	this.rollNum = rollNum;
	this.grade = grade;
  }

  public static void main(String [] args){

	Scanner sc = new Scanner(System.in);
	//StudentArr sr = new StudentArr();

	System.out.print("Enter number of students: ");
	int n = sc.nextInt();
	sc.nextLine();
	StudentArr[] students = new StudentArr[n];
	int i = 0;

	while(n > i) {
	System.out.println("Enter student details " + (i + 1) + ":");

	System.out.print("Enter student name: ");
	String stName = sc.nextLine();

	System.out.print("Enter student roll number: ");
	int strollNum = sc.nextInt();
	sc.nextLine();

	System.out.print("Enter student grade: ");
	String stGrade = sc.nextLine();

	StudentArr s = new StudentArr(stName, strollNum, stGrade);
	students[i] = s;
	
	i++;
	}

	System.out.println("student details: " );
	int sn = 1;
	for (StudentArr st : students) {
	   System.out.println(sn + ". student name: " + st.name + 
			", roll number: " + st.rollNum + 
			", grade: " + st.grade );
	   sn++;
	}
	sc.close();
}


}
