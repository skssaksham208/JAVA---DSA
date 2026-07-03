public class DivideTwoNumbers {
    public int divide(int dividend, int dividor){
        if(dividend == Integer.MIN_VALUE && dividor == -1){
            return Integer.MAX_VALUE;
        }
        boolean isNegative = (dividend<0) ^ (dividor<0);
        dividend = Math.abs(dividend);
        dividor = Math.abs(dividor);
        int quotient = 0;
        while(dividend - dividor >= 0){
            int curDivisor = divisor;
            int curQuotient = 1;
        }

    }
}
