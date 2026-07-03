import java.util.Scanner;

class nextPermutation{
    public static void  permutaion(int[] num){
        int i = num.length - 2;
        while(i>=0 && num[i]>=num[i+1]){
            i--;
        }
        if(i>=0){
            int j = num.length - 1;
            while(j>=0 && num[j]<=num[i]) j--;
            swap(num, i ,j);
        }
        reverse(num, i+1);
    }
    public static void swap(int[] num, int i, int j){
        int temp = num[i];
        num[i] = num[j];
        num[j] = temp;
    }
    public static void reverse(int[] num, int start){
        int end = num.length-1;
        while(start<end){
            swap(num, start, end);
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();   
        }
        permutaion(nums);
        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}