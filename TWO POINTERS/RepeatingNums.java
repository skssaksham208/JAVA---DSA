import java.util.*;

public class RepeatingNums {

    public int findDuplicate(int[] nums){
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            int num = nums[i];
            if(set.contains(num)){
                return num;
            }
            set.add(num);
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] nums = new int[n];
            for(int i=0;i<n;i++){
                nums[i] = sc.nextInt();
            }
            RepeatingNums obj = new RepeatingNums();
            int result = obj.findDuplicate(nums);
            System.out.print(result);
        }
    }