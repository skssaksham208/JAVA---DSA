import java.util.Scanner;

public class PerfectSquare {
    public static int perfectsq(int[] nums){
     int count = 0;
     for(int i=0;i<nums.length;i++){
        int num = nums[i];
        int root = (int)Math.sqrt(num);
        if(root*root==num){
            count++;
        }
     }   
     return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        PerfectSquare obj = new PerfectSquare();
        int res = obj.perfectsq(nums);
        System.out.println(res);
    }
}
