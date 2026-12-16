import java.util.Scanner;
public class TwoSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int data[] = {10,20,30,40,50};
        int ans;

        System.out.println("\nArray is...");
        System.out.print("\n[ ");

        for(int ele : data)
        {
            System.out.print(ele + ",");
        }
        System.out.print(" ]");

        do
        {
            System.out.println("\n\nEnter target:");
            int target = sc.nextInt();

            int output[] = twoSum(data,target);

            System.out.print("\n\nOutput: [" + output[0] + "," + output[1] + "]");

            System.out.println("\n\ndo you want to continue(Y/N):");
            ans = sc.next().charAt(0);
        }
        while(ans == 'Y' || ans == 'y');


    }

    public static int[] twoSum(int[] data, int target)
    {
        for(int i=0; i<data.length; i++)
        {
            for(int j=i+1; j<data.length; j++)
            {
                if(data[i] + data[j] == target)
                {
                    return new int[] {i,j};
                }
            }
        }

        return new int[] {};
    }
    
    
}
