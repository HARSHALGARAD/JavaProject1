package Project3;

import java.util.Scanner;

public class GenerateBill {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Customer Name :");
		
		String name = sc.nextLine();
		
		
		System.out.println("Enter Total Unit :");
		
		int unit = sc.nextInt();
		
		Customer c = new Customer(name,unit);
			c.calculateBill();
			
		}
	}


