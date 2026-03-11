import java.util.Scanner;
import java.util.Arrays;

class Exp_4{
	public static void main(String args[]){
		
		Scanner sc = new Scanner(System.in);
		int temp[];
		temp = new int[7];
		int max= temp[0], min= temp[0],sum=0,count =0;
		System.out.println("Enter 7 Temperature values:  ");
		for(int i = 0; i < 7; i++){
		 	temp[i] = sc.nextInt();
			sum += temp[i];
			count++ ;

	}
		
		for(int i = 1; i < 7; i++){
		if (temp[0] < temp[i]){
		max = temp[i];
		}
		if (temp[0] > temp[i]){
		min = temp[i];
		}
		}
		float avg =(float) sum/count;
		
		System.out.println("Maximum : " + max);
		System.out.println("Minimum : " + min);
		System.out.println("Average : " + avg);


		
	}
}