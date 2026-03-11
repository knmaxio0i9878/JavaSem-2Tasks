import java.util.Scanner;

class Exp_7{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Units Consumed: ");
		int units = sc.nextInt();
		int billAmount = 0;

		if(units <= 100){
		billAmount = units * 5;
	}
		else if(units <= 200){
		billAmount = (100 * 5) + ((units - 100) * 7);
}
	 else {
            billAmount = (100 * 5) + (100 * 7) + ((units - 200) * 9);
        }
	System.out.println("Total Electricity Bill : " + billAmount);
	sc.close();
	}
}