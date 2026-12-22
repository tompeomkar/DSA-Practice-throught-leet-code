public class ReverseNumber {

    public static void main(String[] args) {

        System.out.println("Reverse Number : " + reverse(-123));
        
    }
    
    static public int reverse(int x) {
        int n = x;

        if(x<0)
        {
           x =  -(x);
        }

        int digit =0 ;
        int rev_num = 0;

        while(x != 0)
        {
            digit = x%10;

            if (rev_num > Integer.MAX_VALUE / 10 ||
                (rev_num == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (rev_num < Integer.MIN_VALUE / 10 ||
                (rev_num == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
             
            rev_num = rev_num*10+digit;
            x=x/10;
        }
        
        if(n>0)
        return rev_num;
        else
        return -(rev_num);
    }
   
    
}
