
import java.util.*;

public class MonotoneNum {
    public static int montoneIncDigits(int n){
        char[] arr = String.valueOf(n).toCharArray();
        int num = arr.length;
        for(int i=arr.length-1;i>0;i--){
            if(arr[i]<arr[i-1]){
                arr[i-1]--;
                num=i;
            }
        }
        for(int i=num;i<arr.length;i++){
            arr[i]='9';
        }
        int res=0;
        for(int i=0;i<arr.length;i++){
            res=res*10+(arr[i]-'0');
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(montoneIncDigits(n));
    }
}
