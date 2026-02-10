package taxCal;
import java.util.Scanner;

public class main {
	public static void main(String[] args) {
		
		System.out.println("--------------------------------");
		System.out.println("WELCOME TO TAX CALCULATOR APP ");
		System.out.println("--------------------------------");
		System.out.println("Government Name : "+taxpayer.getGovernmentName());
		System.out.println("Basic Exception Limit : "+taxpayer.getBasicExceptionLimit());
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of the emoplyee :  ");
		String name = sc.nextLine();
		System.out.println("Enter the bank name : ");
		String bankName = sc.nextLine();
		System.out.println("Enter the annual income of the emoplyee:  ");
		double annualIncome = sc.nextDouble();
		if(annualIncome <= taxpayer.getBasicExceptionLimit()) {
			taxpayer t1 = new taxpayer(name , bankName , annualIncome);
			t1.calculateTax();
			t1.displayDetails();
		}
		else {
			System.out.println("Enter the tax rate ; ");
			double taxRate = sc.nextDouble();
			taxpayer t1 = new taxpayer(name , bankName , annualIncome , taxRate);
			System.out.println("The tax needed to pay is "+t1.calculateTax());
			System.out.println("Enter the rebate amount : ");
			double rebate = sc.nextDouble(); 
			System.out.println(t1.calculateTax(rebate));
			t1.displayDetails();
		}
		
		
	}

}
