import java.util.Scanner;
public class java
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int temp = n;
        int sum = 0;
        while (n!=0) {
            int a = n%10;
            sum += a;
            n=n/10;
        }
        if(temp%sum == 0){
            System.out.println("Niven Number");
        }
        else{
            System.out.println("Not a Niven Number");
        }
    }
}