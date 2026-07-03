

public class MaximumSumCircularSubarray {

    public static int MaximumSumCircularSubarray(int [] nums){
        int totalSum = 0;
        int currentMax=nums[0];
        int maxsum=nums[0];
        int currentMin=nums[0];
        int minsum=nums[0];

        for(int i=0;i<nums.length;i++){
            int num = nums[i];
            currentMax = Math.max(num,currentMax+num);
            maxsum = Math.max(maxsum, currentMax);
            currentMin = Math.min(num, currentMin+num);
            minsum = Math.min(minsum, currentMin);

            totalSum = totalSum+num;
        }
        if(maxsum<0){
            return maxsum;
        }
        return Math.max(maxsum, totalSum-minsum);
    }
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in );
        int [] nums = {5,-3,5};
        int result = MaximumSumCircularSubarray(nums);
        System.out.println(result);
    }
}