
import java.util.*;

public class SingleDigitSum {
  public static int getSingleDigitSum(int num){
    while(num>=100){
        int sum = 0;
        while(num>0){
            sum += num%10;
            num /= 10;
        }
        num = sum;
    }
    return num;
  }  
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int num = sc.nextInt();
      int result = getSingleDigitSum(num);
      System.out.println(result);
  }
 
} 
