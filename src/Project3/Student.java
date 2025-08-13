package Project3;

public class Student {
	
String studentName;
int totalClass;
int attendedClass;
	public Student (String studentName,int totalClass , int attendedClass) {
		this.studentName=studentName;
		this.totalClass=totalClass;
		this.attendedClass=attendedClass;
	}
	
	public void getAttedence() {
		System.out.println("Enter the Student name   :"+studentName);
		System.out.println("Enter the Total Class    :"+totalClass);
		System.out.println("Enter the Attended class :"+attendedClass);
	}
}


//Use a constructor to initialize the student name, total classes, and attended classes.
//Hint:

//Create a class Attendance

//Constructor should accept 3 arguments

//Store them as instance variables
