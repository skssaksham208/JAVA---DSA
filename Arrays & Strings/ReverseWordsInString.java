import java.util.Scanner;

public class ReverseWordsInString {
    public String reverseWords(String s){
        s = s.trim().replaceAll("\\s+", " ");
        char[] arr = s.toCharArray();
        int left=0;
        int right=arr.length-1;
        while(left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        int start=0;
        for(int end=0;end<=arr.length;end++){
            if(end==arr.length || arr[end]==' '){
                int l=start;
                int r=end-1;
                while(l<r){
                    char temp=arr[l];
                    arr[l]=arr[r];
                    arr[r]=temp;
                    l++;
                    r--;
                }
                start = end+1;
            }
        }
        return new String(arr);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        ReverseWordsInString obj = new ReverseWordsInString();
        String result = obj.reverseWords(input);
        System.out.print(result);
    }
}
