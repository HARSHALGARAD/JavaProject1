package Project2;

public class Product {
	String name ;
	float price;
	int quantity;
	
	public Product(String name ,float price,int quantity) {
		this.name=name;
		this.price=price;
		this.quantity=quantity;
		
	}
	public void generateBill() {
		float total = price*quantity;
		float discount = 0;
		
		
		if(total>1000) {
			discount = total*0.10f;
			
		}
		float finalAmount = total-discount;
		
		System.out.println("------Bill Summary----");
		System.out.println("product name : "+name);
		System.out.println("Quantity : "+quantity);
		System.out.println("Price per item :"+price);
		System.out.println("Total Amount :"+total);
		
		if(discount >0) {
			System.out.println("Discount (10%): "+discount);
			
		}
		System.out.println("Final Payable :"+finalAmount);
		
	}

}
