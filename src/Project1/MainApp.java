package Project1;

import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter the name : ");
			String name =sc.nextLine();
			
			System.out.println("Enter the Roll No : ");
			int rollNo =sc.nextInt();
			
			System.out.println("Enter the marks : ");
			int marks =sc.nextInt();
			
			
			Student s = new Student(name , rollNo , marks);
			s.getResult();
			
			sc.close();
			
			
		
	}

}
