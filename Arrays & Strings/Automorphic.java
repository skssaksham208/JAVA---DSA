import java.util.Scanner;

public class Automorphic {
    public static void calculateSquare(int n){
        int sq = n*n;
        int digits=0;
        int temp = n;
        while(temp>0){
            digits++;
            temp=temp/10;
        }
        int divisior = (int)Math.pow(10, digits);
        int res = sq%divisior;
        if(res==n){
        System.out.println("Automorphic");
        } else{
            System.out.println("Not Automorphic");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        calculateSquare(n);
    }
}
