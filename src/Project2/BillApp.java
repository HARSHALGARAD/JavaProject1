package Project2;

import java.util.Scanner;

public class BillApp {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Product Name :");
		String name = sc.nextLine();
		
		System.out.println("Enter the Product Price :");
		float price = sc.nextFloat();
		
		System.out.println("Enter the Product Quantity :");
		int quantity= sc.nextInt();
		
		Product p = new Product(name ,price ,quantity);
		p.generateBill();
		
	}
	

}
