import java.util.Scanner;

class Exp_3{
	public static void main(String args[]){
		int basic_salary ;
		int Allowances ;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Salary:  ");
		int salary = sc.nextInt();
		
		System.out.println("Enter Allowance : ");
		int allowance = sc.nextInt();


	
		int gross_salary = salary + allowance;
		int tax_deduction = (gross_salary*10)/100;
		int net_salary = gross_salary - tax_deduction;

		
		System.out.println("Gross Salary : " + gross_salary);
		System.out.println("Tax Deduction : " + tax_deduction);
		System.out.println("Net Salary : " + net_salary);


		
}
	}