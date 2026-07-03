

public class Leetcode744 {

    public char nextGreatestLetter(char[] letters, char target){
        int left=0;
        int right=letters.length-1;
        char ans = letters[0];

        while(left<=right){
            int mid = left+(right-left)/2;
            if(letters[mid]>target){
                ans = letters[mid];
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
       char[] letters = {'d','j','m'};
       char target = 'e';

       Leetcode744 obj = new Leetcode744();
       char result = obj.nextGreatestLetter(letters, target);
       System.out.println("Answers: " + result);
    }
}