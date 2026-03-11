import java.util.Scanner;

 class Exp_9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter number of sellers: ");
        int numSellers = sc.nextInt();
        int[] prices = new int[numSellers];



        System.out.print("Enter prices: ");
        for (int i = 0; i < numSellers; i++){
          prices[i] =sc.nextInt();
  }

        int lowestPrice = prices[0];
        int highestPrice = prices[0];

        for (int i = 1; i < numSellers; i++){
            if (prices[i] < lowestPrice){
                lowestPrice = prices[i];
}
            if (prices[i] > highestPrice){
                highestPrice = prices[i];
}
        }

        System.out.println("Lowest Price: " + lowestPrice);
        System.out.println("Highest Price: " + highestPrice);

        sc.close();
    }
}
