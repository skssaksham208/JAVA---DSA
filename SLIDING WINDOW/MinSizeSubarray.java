//package SLIDING WINDOW;

import java.util.Scanner;

public class MinSizeSubarray {
    public int minSubarray(int[] nums, int target){
        int left=0;
        int sum = 0;
        int minLen=Integer.MAX_VALUE;
        for(int right=0;right<nums.length;right++){
            sum += nums[right];
            while (sum>=target) {
                minLen = Math.min(minLen, right-left+1);
                sum -= nums[left];
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int target = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        MinSizeSubarray obj = new MinSizeSubarray();
        int res = obj.minSubarray(nums, target);
        System.out.print(res);
    }
}
