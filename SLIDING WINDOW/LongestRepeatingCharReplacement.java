public class LongestRepeatingCharReplacement {
    public int characterReplacement(String s, int k){
        int left=0;
        int maxFreq=0;
        int maxLen=0;

        int[] freq = new int[26];
        for(int right=0;right<s.length();right++){
            freq[s.charAt(right)-'A']++;
            maxFreq=Math.max(maxFreq, freq[s.charAt(right)='A']);
            if((right-left+1)-maxFreq>k){
                freq[s.charAt(right)-'A']--;
                left++;
            }
             maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLen;
    }
    
}
