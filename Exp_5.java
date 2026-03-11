import java.util.Scanner;
import java.util.Arrays;

class Exp_5{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number of Books : ");
		int books = sc.nextInt();
		int[] books_rack = new int[books];

		System.out.println("Books in Rack : ");

		for(int i= 0;i < books;i++){
		books_rack[i] = sc.nextInt();
	}
		System.out.println("Enter Book index to check : ");
		int book_index = sc.nextInt();
		
		boolean flag = false;
		for(int i= 0; i < books;i++){
		if(book_index == books_rack[i]){
			flag = true;
}	
	
	}
		if(flag == true){
			System.out.println("Book Available");
		}
		else{
			System.out.println("Book Not Available");		
}

		sc.close();
		
	}
}