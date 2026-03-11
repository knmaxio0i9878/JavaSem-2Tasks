import java.util.Scanner;

class Exp_6{
	public void main(String[] args){
		String defined_username = "admin";
		String defined_password = "admin123";

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Username: ");
		String username = sc.nextLine();
		
		System.out.print("Enter Password: ");
		String password = sc.nextLine();


		if(username.equals(defined_username) && password.equals(defined_password)){
			System.out.println("Login Successful");
		}
		else{
			System.out.println("Login Failed: Incorrect Username & password");
		}
		sc.close();
	}
}