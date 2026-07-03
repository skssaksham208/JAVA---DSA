import java.util.*;
import java.util.HashMap;
import java.util.Scanner;

class LongestSubstringWithoutRepeatingchar {
    public int lengthOfLongestSubstring(String s) {
     int res=0;
     int left=0;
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

        // input string
        String s = sc.nextLine();

        LongestSubstringWithoutRepeatingchar obj = new LongestSubstringWithoutRepeatingchar();
        int result = obj.lengthOfLongestSubstring(s);

        System.out.println(result);

        sc.close();

    }
}