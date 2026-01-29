package MethodOverriding;

public class C_04_BrackBank extends C_03_BDBank_Parent {

	public void homeLoanRate() {
		// TODO Auto-generated method stub
		System.out.println("Brack Bank home loan is 8%");
	}
	public static void main(String[] args) {
		C_03_BDBank_Parent obj1=new C_03_BDBank_Parent();
		obj1.homeLoanRate();
		C_04_BrackBank obj2=new C_04_BrackBank();
		obj2.homeLoanRate();
	}

}
