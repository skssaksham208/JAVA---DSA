
import java.util.*;

public class ReverseDivisibleBy3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start=sc.nextInt();
        int end=sc.nextInt();
        int count=0;
        for(int num=start;num<=end;num++){
            int reverse=0;
            int temp=num;
            while(temp>0){
                int digit=temp%10;
                reverse=reverse*10+digit;
                temp=temp/10;
            }
            if(reverse%3==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
