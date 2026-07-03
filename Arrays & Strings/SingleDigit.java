import java.util.Scanner;

public class SingleDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        long sum = 0;
        int temp=N;
        while(temp>0){
            sum+=temp%10;
            temp=temp/10;
        }
        sum=sum*K;
        while(sum>=10){
            long tempSum=0;
            while(sum>0){
                tempSum+=sum%10;
                sum=sum/10;
            }
            sum=tempSum;
        }
        System.out.println(sum);
    }
}
