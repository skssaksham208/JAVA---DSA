import java.util.Scanner;
public class removeDigitsfromMiddle {
    public static int removeDigit(int n, int digit){
        int res = 0; 
        int place = 1;
        while(n>0){
            int last = n%10;
            if(last!=digit){
                res = last*place + res;
                place*=10;
            }
            n=n/10;
        }
        return  res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int digit = sc.nextInt();
        System.out.println(removeDigit(n, digit));
    }
}
