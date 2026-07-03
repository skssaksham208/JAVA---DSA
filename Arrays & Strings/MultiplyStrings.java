public class MultiplyStrings {
    public String multiply(String num1, String num2){
        if (num1.equals("0") || num2.equals("0"))
            return "0"; 

        char[] s1 = reverse(num1);
        char[] s2 = reverse(num2);
        int[] res = new int[s1.length + s2.length];

        for(int i = 0; i < s1.length; i++){
            int carry = 0;
            for(int j = 0; j < s2.length; j++){
                int n1 = s1[i] - '0';
                int n2 = s2[j] - '0';

                int sum = (n1 * n2) + res[i + j] + carry;
                res[i + j] = sum % 10;
                carry = sum / 10;
            }

            if(carry > 0){
                res[i + s2.length] += carry;
            }
        } 

        int i = res.length - 1;
        while (i > 0 && res[i] == 0) {
            i--;
        }

        StringBuilder sb = new StringBuilder();
        while (i >= 0) {
            sb.append(res[i]);
            i--;
        }

        return sb.toString();
    }

    private char[] reverse(String num){
        char[] arr = num.toCharArray();
        int start = 0;
        int end = num.length() - 1;

        while(start < end){
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }

    public static void main(String[] args) {
        MultiplyStrings obj = new MultiplyStrings();
        String result = obj.multiply("123", "45");
        System.out.println(result);  
    }
}
