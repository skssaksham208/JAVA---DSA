
import java.util.*;
public class LongestSubstringWithoutRepeating {
    public int lengthOfSubstring(String s){
        int res=0; int left=0;
        Map<Character, Integer> map = new HashMap<>();
        char[] arr = s.toCharArray();
         int right=0;
         for(;right<s.length();right++){
            int idx = map.getOrDefault(arr[right], -1);
            if(idx!=-1 && idx>=left){
                res = Math.max(res, right-1-left+1);
                left=idx+1;
                }
                map.put(arr[right], right);
            }  
            return Math.max(res, right-1-left+1);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            LongestSubstringWithoutRepeating obj = new LongestSubstringWithoutRepeating();
            String input = sc.nextLine();
            int result = obj.lengthOfSubstring(input);
            System.out.println(result);
        }
    }