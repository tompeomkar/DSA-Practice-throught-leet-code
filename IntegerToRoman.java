import java.util.Scanner;

public class IntegerToRoman {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String roman = "";

        System.out.println("\nEnter number : ");
        int num = sc.nextInt();


        

        System.out.println("\n\nRoman : " + withinTen(num,roman));

    }

    public static String withinTen(int num, String roman)
        {
            

            if(num<=5)
            {
            

                if(num == 5)
                {
                    roman =roman.concat("V");
                    
                }
                else if(num == 5-1)
                {
                    roman =  roman.concat("IV");;
                }
                else
                {
                    for(int i=0; i<num/1; i++)
                    {
                        roman = roman.concat("I");
                    }
                }
            
            }
            else{

                    if(num == 10)
                    {
                        roman = roman.concat("X");
                    }
                    else if(num == 10-1)
                    {
                        roman =  roman.concat("IX");
                    }
                    else
                    {
                        roman = roman.concat("V");

                        for(int i=5; i<num/1; i++)
                        {
                            roman = roman.concat("I");
                        }
                    }
                }
            return roman;
        }

}
