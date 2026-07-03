// import java.util.Scanner;

// public class method {

//     // public static void printHelloWorld(){
//     //     System.out.println("hello world");
//     //     System.out.println("hello world");
//     // }
//     public static int calculationSum(int num1, int num2){
//         int sum = num1 + num2;
//         return sum;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = calculationSum(a, b);
//         System.out.println("sum is : " + sum);
//     }
// }

// public class method {

//     public static int calculationSum(int num1, int num2){
//         int sum = num1 + num2;
//         return sum;
//     }
//     public static void main(String[] args) {
//         int a=5;
//         int b=10;

//         int temp=a;
//         a=b;
//         System.out.println("a = "+a);
//          System.out.println("b = "+b);         
//     }
// }
  
import java.util.Scanner;
public class method {

    public static int calculationProduct(int a, int b){
        int product = a*b;
        return product;
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
         int a = sc.nextInt();
         int b = sc.nextInt();
         int product = calculationProduct(a, b);
         System.out.println("product is : " + product);
    }
}
