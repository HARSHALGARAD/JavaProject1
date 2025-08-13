package Project1;

public class Student {
	
	String name;
	int rollNo;
	int marks;
	
	public Student(String name ,int rollNo, int marks) {
		
		this.name=name;
		this.rollNo=rollNo;
		this.marks=marks;
		
	}
	// Method to display result using if-else
	public void getResult() {
		System.out.println("..........Result Desplay.........");
		System.out.println("Student Name    :" +name);
		System.out.println("Student Roll No :" +rollNo);
		System.out.println("Student marks   :"+marks);
	
	if(marks >= 90 ) {
		System.out.println("Gread A   :");
	}
	 else if(marks >= 75 ) {
		 System.out.println("Gread B  :");
		
	}
	 else if(marks >= 50 ) {
		 System.out.println("Gread c  :");

}
	 else {
		 System.out.println("You are Failed");
	 }
}
}