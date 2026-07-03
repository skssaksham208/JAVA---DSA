import java.util.Scanner;

public class spyNumber {
 public static void SpyNumber(int n){
    int sum=0;
    int product=1;
    int temp=n;
    while(temp>0){
        int digit = temp%10;
        sum+=digit;
        product*=digit;
        temp=temp/10;
    }
    if(sum==product){
        System.out.println("spy num");
    } else{
        System.out.println("not spy");
    }
 }   
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    SpyNumber(n);
 }
}
