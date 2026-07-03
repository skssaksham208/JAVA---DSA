
import java.util.*;
public class UnionOfSortedArrays {
    public static List<Integer> findUnion(int[] arr1, int[] arr2){
        int i=0;
        int j=0;
        List<Integer> res = new ArrayList<>();
        while(i<arr1.length && j<arr2.length){
            if(i>0 && arr1[i]==arr1[i-1]){
                i++;
                continue;
            }
            if(j > 0 && arr2[j] == arr2[j-1]){
                j++;
                continue;
            }
            if(arr1[i]<arr2[j]){
                res.add(arr1[i]);
                i++;
            } else if(arr1[i]>arr2[j]){
                res.add(arr2[j]);
                j++;
            } else{
                res.add(arr1[i]);
                i++;
                j++;
            }
        }
        while(i<arr1.length){
            if(i==0 || arr1[i]!=arr1[i-1]){
                res.add(arr1[i]);
            }
            i++;
        }
        while(j<arr2.length){
            if(j==0 || arr2[j]!=arr2[j-1]){
                res.add(arr2[j]);
            }
            j++;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[] arr1 = new int[n];
        int[] arr2 = new int[m];
        for(int i=0;i<n;i++){
            arr1[i] = sc.nextInt();
        }
        for(int i=0;i<m;i++){
            arr2[i] = sc.nextInt();
        }
        UnionOfSortedArrays obj = new UnionOfSortedArrays();
        List<Integer> result = obj.findUnion(arr1, arr2);
        System.out.print(result);
    }
}
