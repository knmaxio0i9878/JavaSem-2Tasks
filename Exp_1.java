import java.util.Scanner;

class Exp_1{
	public static void main(String args[]){
		Scanner scanner = new Scanner(System.in);
	
		
		System.out.println("Enter Number of Subjact: ");
		int subjact = scanner.nextInt();
		
		int i=0;
		int total_marks= 0;
		while(i < subjact){
		
			System.out.println("Enter Marks : ");
			int marks = scanner.nextInt();	
			total_marks += marks;
			i++;

}

		
		
		
		int avg = total_marks/subjact;
		System.out.println("Average: "+ avg);
		if(avg >= 90){
			System.out.println("Grade: A");
		}
		else if(avg >= 80){
			System.out.println("Grade: B");
		}
		else if(avg >= 70){
			System.out.println("Grade: c");
		}
		else {
			System.out.println("Grade: F");
		}	
		scanner.close();

	}
}