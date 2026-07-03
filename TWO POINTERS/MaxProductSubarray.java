

public class MaxProductSubarray {
    public static int maxproductsubarray(int[] nums){
        int maxproduct=nums[0];
        int currmax=nums[0];
        int currmin=nums[0];
        for(int i=1;i<nums.length;i++){
            int num = nums[i];
            if(num<0){
                int temp=currmax;
                currmax=currmin;
                currmin=temp;
            }
            currmax=Math.max(num, currmax*num);
            currmin=Math.min(num, currmin*num);
            maxproduct=Math.max(maxproduct,currmax);
        }
        return maxproduct;
    }
    public static void main(String[] args) {
        int[] nums = {-2,-3,4};
        int result = maxproductsubarray(nums);
        System.out.print(result);
    }
}
