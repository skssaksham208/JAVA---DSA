import java.util.Scanner;
public class CountDigits {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count=0;
        int temp = n;
        if(n==0){
            count++;
        } else{
            while (temp>0) {
            temp=temp/10;
            count++;
        }
    }
    System.out.println(count);
}
}