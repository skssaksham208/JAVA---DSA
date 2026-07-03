import java.util.*;

public class FourSum {
    public List<List<Integer>> fourSum(int[] nums, int target){
        if(nums==null || nums.length<4) return new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-3;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<nums.length-2;j++){
                if(j>i+1 && nums[j]==nums[j-1]) continue;
                    int left = j+1;
                    int right = nums.length-1;
                    while(left<right){
                        long sum = (long)nums[i]+nums[j]+nums[left]+nums[right];
                        if(sum==target){
                            res.add(Arrays.asList(nums[i],nums[j],nums[left],nums[right]));
                            left++;
                            right--;
                            while(left<right && nums[left]==nums[left-1]) left++;
                            while(left<right && nums[right]==nums[right+1]) right--;
                        } else if(sum<target){
                            left++;
                        } else{
                            right--;
                        }
                }
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        FourSum obj = new FourSum();
        List<List<Integer>> result = obj.fourSum(nums, target);
        System.out.print(result);
        sc.close(); 
    }
}
