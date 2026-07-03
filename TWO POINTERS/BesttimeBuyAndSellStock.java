
import java.util.Scanner;

public class BesttimeBuyAndSellStock {
    public static int maxProfit(int [] prices){
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int i=0;i<prices.length;i++){
            int price = prices[i];
            if(price<minPrice){
                minPrice = price;
            } else{
                int profit = price-minPrice;
                maxProfit = Math.max(maxProfit,profit);
            }
        }
            return maxProfit;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int [] prices = new int[n];
            for(int i=0;i<n;i++){
                prices[i] = sc.nextInt();
            }
            int result = maxProfit(prices);
            System.out.print(result);
    }
}
