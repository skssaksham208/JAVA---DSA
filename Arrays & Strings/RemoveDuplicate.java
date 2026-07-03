import java.util.Scanner;

public class RemoveDuplicate {

    public static int removedup(int[] nums){
        if(nums.length == 0) return 0;

        int count = 0;

        for(int i = 1; i < nums.length; i++){
            if(nums[i] != nums[count]){
                count++;
                nums[count] = nums[i];
            }
        }
        return count + 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter sorted elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int k = removedup(nums);

        System.out.println("Unique elements count: " + k);
        System.out.print("Array after removing duplicates: ");

        for(int i = 0; i < k; i++){
            System.out.print(nums[i] + " ");
        }
    }
}
