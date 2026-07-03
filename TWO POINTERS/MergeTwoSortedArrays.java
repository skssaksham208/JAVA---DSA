
import java.util.*;

public class MergeTwoSortedArrays {

    public void mergerSortedarrays(int[] num1, int m, int[] num2, int n ){
        int idx = m+n-1;
        int i = m-1;
        int j = n-1;
        while(i>=0 && j>=0){
            if(num1[i]>=num2[j]){
                num1[idx] = num1[i];
                idx--;
                i--;
            } else{
                num1[idx] = num2[j];
                idx--;
                j--;
            }
        }
        while(j>=0){
            num1[idx] = num2[j];
            idx--;
            j--;
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            
            int[] num1 = new int[m+n];
            int[] num2 = new int[n];
            for(int i=0;i<m;i++){
                num1[i] = sc.nextInt();
            }
            for(int i=0;i<n;i++){
                num2[i] = sc.nextInt();
            }
            MergeTwoSortedArrays obj = new MergeTwoSortedArrays();
            obj.mergerSortedarrays(num1, m,num2,n);
            for(int i=0;i<num1.length;i++){
                System.out.print(num1[i] + " ");
            }
            int total = m+n;
            System.out.println();
            if(total%2==0){
                int mid1 = num1[(total/2)-1];
                int mid2 = num1[total/2];
                System.out.print(mid1+mid2);
            } else{
                int mid = num1[(total/2)];
                System.out.print(mid);
            }
        }
    }
}