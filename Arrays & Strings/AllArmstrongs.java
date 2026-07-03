
import java.util.*;

public class AllArmstrongs {
    public static boolean isArmstrong(int num){
        int orig = num;
        int sum=0;
        int temp=num;
        int digits=0;
        while(temp>0){
            digits++;
            temp=temp/10;
        }
        temp=num;
        while(temp>0){
            int digit=temp%10;
            sum+=Math.pow(digit, digits);
            temp/=10;
        }
        return sum==orig;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        boolean found = false;
        for(int i=start;i<=end;i++){
            if(isArmstrong(i)){
                System.out.println(i + " ");
                found = true;
            }
        }
        if(!found){
            System.out.println(-1);
        }
        sc.close();
    }
}
