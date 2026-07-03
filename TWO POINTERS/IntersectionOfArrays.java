
import java.util.*;

public class IntersectionOfArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();   // used to define the size of the array
        int n = sc.nextInt();
        
        int[] num1 = new int[m];    // used to initialize the array
        int[] num2 = new int[n];

        for(int i=0;i<m;i++){           // used to add elements in arr1
            num1[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){       // used to add elements in array2
            num2[i] = sc.nextInt();
        }
        int i=0;
        int j=0;
        while(i<m && j<n){              // check the size of the arr1&2
        if(num1[i]==num2[j]){
            System.out.print(num1[i] + " ");
            i++;
            j++;
        } else if(num1[i]<num2[j]){
            i++;
        } else{
            j++;
        }
        }
        sc.close();
    }
}
