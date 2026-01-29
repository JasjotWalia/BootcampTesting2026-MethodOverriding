package MethodOverloading;

class Payment{
	void pay(int amount) {
		System.out.println("Paying Cash: "+amount);
	}
	void pay(int amount,String cardType) {
		System.out.println("Paying "+amount+" using "+cardType);
	}
	void pay(double amount) {
		System.out.println("Paying online: "+amount);
	}
}
public class DemoMethodOver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Payment p=new Payment();
		p.pay(1000);
		p.pay(2500, " SBI Credit Card");
		p.pay(1999.99);
	}

}
