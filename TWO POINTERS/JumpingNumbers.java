import java.util.*;
public class JumpingNumbers {

    public static boolean isJumping(int n){
        if(n<10) return true;
        int prevDigit=n%10;
        n=n/10;
        while(n>0){
            int currentDigit=n%10;
            if(Math.abs(currentDigit-prevDigit)!=1){
                return false;
            }
             prevDigit=currentDigit;
             n=n/10;
        }
         return true;
    }
    // public static void getjumpingnumbers(int X){
    //     for(int i=0;i<=X;i++){
    //         if(isJumping(i))
    //             System.out.print(i + " ");
    //     }
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        for(int i=0;i<=X;i++){
            if(isJumping(i)){
             System.out.print(i + " ");
            }
        }   //getjumpingnumbers(X);
    }
}