package taxCal;

public class taxpayer {
	private static String governmentName;
	private static double basicExceptionLimit;
	private String bankName;
	private String taxpayerName;
	private double annualIncome;
	private double taxRate;
	
	static {
		governmentName = "Indian Government";
		basicExceptionLimit = 100000;
	}
	
	public static String getGovernmentName() {
		return governmentName;
	}
	
	public static double getBasicExceptionLimit() {
		return basicExceptionLimit;
	}
	
	taxpayer(){
		this.taxpayerName = "";
		this.annualIncome = 0;
		this.taxRate = 0;
		this.bankName = "";
	}
	
	taxpayer(String name , double annualIncome){
		this.taxpayerName = name;
		this.annualIncome = annualIncome;
	}
	
	taxpayer(String name , String bankName , double annualIncome){
		this.taxpayerName = name;
		this.bankName = bankName;
		this.annualIncome = annualIncome;
	}
	
	 taxpayer(String name , String bankName , double annualIncome , double taxRate){
		this.taxpayerName = name;
		this.bankName = bankName;
		this.annualIncome = annualIncome;
		this.taxRate = taxRate;
	}
	public double calculateTax() {
		double tax;
		if(this.annualIncome <= basicExceptionLimit) {
			tax = 0;
			System.out.println("No tax needed to pay ");
		}
		else {
			tax = this.taxRate * (this.annualIncome / 100) + this.annualIncome;
			 return tax;
		}
		 return 0; 
	}
	public double calculateTax(double rebate) {
		double tax = this.calculateTax();
		 if(rebate <0 || rebate > tax) {
			System.out.println("Invalid amount or exceeded the limit");
		}
		else {
			System.out.println("Rebate applied successfully");
			System.out.println("Tax before rebate : "+tax);
			System.out.print("Tax after rebate : ");
			return tax - rebate;
		}
		return 0;
	}
	public void displayDetails()
	{
		System.out.println("--------------------------------");
		System.out.println("EMPLOYEE DETAILS : ");
		System.out.println("Employee name : "+this.taxpayerName);
		System.out.println("Bank name : "+this.bankName);
		System.out.println("Annual income of the employee : "+this.annualIncome);
		System.out.println("--------------------------------");
	}
}
