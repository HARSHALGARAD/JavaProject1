package Project4;

import java.util.Scanner;

public class HospitalApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Patiant Name  :");
		String name=sc.nextLine();
		
		System.out.println("Enter the Patiant Age   :");
		int age = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter the Patiant Disease :");
		String disease=sc.nextLine();
		
		System.out.println("The Patiant is Admitted (True/False) :");
		boolean admitted =sc.nextBoolean();
		
		Patiant p = new Patiant(name,age,disease,admitted);
		p.patiantInformation();
		
		sc.close();
		
		}
		
		
	}
/*Enter patient name: Harshal
Enter age: 25
Enter disease: Fever
Is the patient admitted? (true/false): true

--- Patient Details ---
Name       : Harshal
Age        : 25
Disease    : Fever
Status     : Admitted*/


