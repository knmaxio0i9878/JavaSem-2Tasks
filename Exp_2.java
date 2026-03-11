import java.util.Scanner;

class Exp_2{
	public static void main(String args[]){
		int balance = 5000;
		int deposite = 0, withdraw = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Transaction type(1- Deposite, 2- Withdraw): ");
		int transaction_type = sc.nextInt();
		
		System.out.println("Enter Amount : ");
		int amount = sc.nextInt();


	
	if(transaction_type == 1){
		 balance = amount + balance;
		System.out.println("Transaction Successful");
			System.out.println("Updated Balance : " + balance);
	}
	else if(transaction_type == 2){
		 balance = balance - amount;
		if(balance  > amount){
			System.out.println("Transaction Successful");
				System.out.println("Updated Balance : " + balance);	
		}
		else{
			System.out.println("Transaction failed due overlimit amount");
			
		}
	}
	else{
		System.out.println("choose 1 or 2");
	}




		
}
	}