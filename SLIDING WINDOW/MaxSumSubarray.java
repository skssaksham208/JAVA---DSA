import java.util.Scanner;

public class MaxSumSubarray {

    public static int maxsumsubarray(int[] nums, int k){
        int sum = 0;
        for(int i=0;i<k;i++){
            sum = sum+nums[i];
        }
        int maxSum = sum;
        for(int i=1;i<=nums.length-k;i++){
            sum = sum - nums[i-1] + nums[i+k-1];
            if(sum>maxSum){
                maxSum = sum;
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        MaxSumSubarray obj = new MaxSumSubarray();
        int res = obj.maxsumsubarray(nums, k);
        System.out.print(res);
    }
}