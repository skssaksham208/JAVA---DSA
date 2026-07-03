import java.util.Scanner;

public class lengthOfLast {

    public int lengthoflastword(String s){
        int count = 0;
        int i = s.length()-1;
        while(i>=0 && s.charAt(i)==' '){
            i--;
        }
        while(i>=0 && s.charAt(i)!=' '){
            count++;
            i--;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        lengthOfLast obj = new lengthOfLast();
        int result = obj.lengthoflastword(s);
        System.out.println(result);

    }
}