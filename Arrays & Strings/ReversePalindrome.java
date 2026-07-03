
import java.util.*;

public class ReversePalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int left=sc.nextInt();
        int right=sc.nextInt();
        for(int num=left;num<=right;num++){
            int original=num;
            int temp=num;
            int reverse=0;
            while(temp>0){
                int digit=temp%10;
                reverse=reverse*10+digit;
                temp=temp/10;
            }
             if(reverse==original){
                System.out.println(num + "Palindrome");
            }else{
                System.out.println(num + "Not Palindrome");
            }
        }
    }
}
