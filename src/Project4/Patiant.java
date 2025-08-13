package Project4;

public class Patiant {
	String name;
	int age;
	String disease;
	boolean admitted;
	
	public Patiant(String name,int age,String disease,boolean admitted) {
		this.name=name;
		this.age=age;
		this.disease=disease;
		this.admitted=admitted;
		
	}
	public void patiantInformation() {
		System.out.println("=======Show Details of the patiant=======");
		System.out.println("patiant Name :"+name);
		System.out.println("patiant Age  :"+age);
		
		System.out.println("patiant Disease :"+disease);
		
		if (admitted) {
			System.out.println("The Status of Patiant : Admitted");
			
		} else {
			System.out.println("The status of Patiant : Not Addmited ");

		}
	}
	

}


/*. Hospital Patient Record
🔹 Description:
Manage patient information like name, age, disease, admitted or not.

🔹 Features:

Input patient info

Show details

Admission check (if admitted == true)

🔹 Concepts Used:
Scanner → Patient data input
Constructor → Patient object
If-Else → Admission status check
Two-Class → Patient, HospitalApp*/