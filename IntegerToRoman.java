import java.util.Scanner;

public class IntegerToRoman {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String roman = "";

        System.out.println("\nEnter number : ");
        int num = sc.nextInt();


        if(num<=5)
        {
           int d = 5-num;
           
           if(d == 5-1)
           {

            roman = roman.concat("IV");
             
           }
           else
           {
             for(int i=0; i<d; i++)
             {
                roman = roman.concat("I");
             }
           }
           
        }
       
        System.out.println("\n\nRoman : " + roman);

    }
    
}
