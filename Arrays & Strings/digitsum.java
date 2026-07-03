import java.util.Scanner;

public class digitsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        int count=0;
        for(int num=start; num<=end; num++){
            int getdigitsum=0;
            int temp=num;
            while(temp>0){
                getdigitsum += temp%10;
                temp = temp/10;
            }
            if(getdigitsum%2==1){
                count++;
            }
        }
        System.out.println(count);
    }
}
