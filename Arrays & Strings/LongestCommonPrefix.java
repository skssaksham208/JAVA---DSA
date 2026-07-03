public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strings){
        if(strings == null || strings.length == 0)
        return "";

        String prefix = strings[0];
        
        for(int i = 1; i< strings.length; i++){
            while(!strings[i].startsWith(prefix)){
                prefix = prefix.substring(0, prefix.length() - 1);

                if(prefix.isEmpty()){
                    return "";
                }
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        String[] input1 = {"flower", "flow", "flight"};
        String[] input2 = {"dog", "racecar", "car"};

        System.out.println("Output 1: " + longestCommonPrefix(input1)); 
        System.out.println("Output 2: " + longestCommonPrefix(input2)); 
    }
}
