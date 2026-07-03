public class LargestNumbers {
    public static int getLargest(int nums[]){
        int Largest = Integer.MIN_VALUE;
        int Smallest = Integer.MAX_VALUE;
        for(int i = 0 ; i < nums.length ; i++){
            if(Largest < nums[i]){
                Largest = nums[i];
            }
            if(Smallest > nums[i]){
                Smallest = nums[i];
            }
        }
        System.out.println("Smallest number is : " + Smallest);
        return Largest;
    }
    public static void main(String[] args) {
        int nums[] = {1,2,4,6,3};
        System.out.println("Largest number is : " + getLargest(nums));

    }
}
