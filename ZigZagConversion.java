public class ZigZagConversion {
    public static void main(String[] args) {

        String s = "PAYPALISHIRING";

        String result = convert(s,3);

        System.out.println("\n\nResult : " + result);

    }

    static public String convert(String s, int numRows) {

        if(s.length() == 1)
        {
            return s;
        }

        if(numRows == 1)
        {
            return s;
        }

        String str[]=new String[numRows];

        //initialise
        for(int i=0; i<numRows; i++)
        {
            str[i] = "";
        }

         int index = 0;
        int i=0;
        int j=0;

       while(index<s.length())
       {
            while(index<s.length() && i<numRows)
            {
                str[i] += (s.charAt(index++));
                i++;
            }

            i -= 2;
            j++;

            while(index < s.length() && i>=0)
            {

                str[i] += (s.charAt(index++));

                i--;
                j++;
            }

            i=1;
            j--;
        
       }

       String result = "";

       for(  j=0; j<numRows; j++)
       {
        result += (str[j]);
       }

       return result;
        
    }

}
