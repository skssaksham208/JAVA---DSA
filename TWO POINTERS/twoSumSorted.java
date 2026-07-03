
import java.util.*;


public class twoSumSorted {

    public int[] twoSum(int[] num, int target){
        int left=0;
        int right=num.length-1;
        while (left<right) {
            int sum =num[left]+num[right];
            if(sum==target){
                return new int[]{left+1,right+1};
            } else if (sum>target) {
                right--;
            } else{
                left++;
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] num = new int[N];
        for(int i=0;i<N;i++){
            num[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        twoSumSorted obj = new twoSumSorted();
        int[] res = obj.twoSum(num, target);
        System.out.print(res[0] + " " + res[1]);
    }
}