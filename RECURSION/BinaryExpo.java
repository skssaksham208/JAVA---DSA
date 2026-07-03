import java.util.Scanner;

class BinaryExpo {
    public long power(long x, long n) {
    long mod = 1000000007;
    long result = 1;

    while (n > 0) {

        // if n is odd
        if (n % 2 == 1) {
            result = (result * x) % mod;
        }

        // square the base
        x = (x * x) % mod;

        // divide power
        n = n / 2;
    }
    return result;
    }    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            long x = sc.nextInt();
            long n = sc.nextInt();
    }
}
