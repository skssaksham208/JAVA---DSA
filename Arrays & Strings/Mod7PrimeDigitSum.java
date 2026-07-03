
import java.util.*;

public class Mod7PrimeDigitSum {

    static boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
    static int getDigitSum(int num){
        int sum=0;
        while(num>0){
            sum+=num%10;
            num = num/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start=sc.nextInt();
        int end=sc.nextInt();
        int count=0;
        for(int num=start;num<=end;num++){
            if(num%7==0){
                int digitsum = getDigitSum(num);
                if(isPrime(digitsum)){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}