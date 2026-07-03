
import java.util.*;

public class neon {
    public static void neonNumber(int n){
        int sq = n*n;
        int orig=n;
        int sum=0;
        while(sq>0){
           int digits = sq%10;
           sum+=digits;
            sq=sq/10;
        }
        if(sum == orig){
            System.out.println("neon");
        } else{
            System.out.println("not neon");
        }
    }   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        neonNumber(n);
    }
}
