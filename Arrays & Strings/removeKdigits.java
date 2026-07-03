
import java.util.*;

public class removeKdigits {
    public static String removeKdigits(String num, int k){
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<num.length();i++){
            char ch = num.charAt(i);
            while(!stack.isEmpty() && k>0 && ch<stack.peek()){
                stack.pop();
                k--;
            }
            stack.push(ch);
        }

        //remove k elements form right side;
        // while(k>0){
        //     stack.pop();
        //     k--;
        // }

        //convert stack to sringbuilder
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            if(k>0){
                stack.pop();
                k--;
            } else {
                sb.insert(0, stack.pop());
            }
        }
        // remove the leading zeros
        while(sb.length()>0 && sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        return (sb.length() == 0) ? "0" : sb.toString();    
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        int k = sc.nextInt();
        System.out.println(removeKdigits(num,k));
    }
}
