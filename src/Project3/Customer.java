package Project3;

public class Customer {

	String name;
	int unit;
	
	public Customer(String name ,int unit) {
		this.name=name;
		this.unit=unit;
		
		
	}
	public void calculateBill() {
		
		double bill;
		
		if(unit <=100) {
			
			bill = unit*1.0;
			
		}else if(unit<=300) {
			bill = (100*1.0)+((unit-100)*2.0);
			
			
		}
		else {
			bill = (100*1.0)+(200*2.0)+((unit-300)*3.0);
		}
		System.out.println("-------Elecricity Bill---------");
		System.out.println("Customer name       :"+name);
		System.out.println("Total Unit Cunsumed :"+unit);
		System.out.println("Total Amount        :"+bill);
	}
}
