import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if(nums == null || nums.length < 3) return result;
        //sort the array
        Arrays.sort(nums);

        //fix the first number
        for(int i = 0; i < nums.length - 2; i++) {

            // skip duplicate i
            if(i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = nums.length - 1;

            //apply 2 sum code
            while(left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if(sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    left++;
                    right--;

                    // skip duplicate left
                    while(left < right && nums[left] == nums[left - 1]) left++;

                    // skip duplicate right
                    while(left < right && nums[right] == nums[right + 1]) right--;

                } else if(sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        ThreeSum obj = new ThreeSum();
        List<List<Integer>> result = obj.threeSum(nums);
        System.out.print(result);
        sc.close();
    }
}