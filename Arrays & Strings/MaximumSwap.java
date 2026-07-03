import java.util.Scanner;

public class MaximumSwap {
    public static int maximumSwap(int num){
        //convert number to array of digits
        char[] ch = String.valueOf(num).toCharArray();
        // stores last occurence of each digits
        int[] last = new int[10];
        for(int i=0;i<ch.length;i++){
            last[ch[i]-'0'] = i;
        }
        // traverse from left to right
        for(int i=0;i<ch.length;i++){
            int current = ch[i] - '0';
            for(int d=9;d>current;d--){
                if(last[d]>i){
                    char temp = ch[i];
                    ch[i] = ch[last[d]];
                    ch[last[d]] = temp;
                    return Integer.parseInt(new String(ch));
                }
            }
        }
        return num;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner((System.in));
        int num = sc.nextInt();
        System.out.println(maximumSwap(num));
    }
}
