import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MedianOfTwoSortedArray {
    public static void main(String[] args) {

        int arr1[] = {10,20,30};

         int arr2[] = {40,50,60};

       double median =  findMedianSortedArrays(arr1,arr2);
       

       System.out.println("\n\nMedian = " + median);
        
    }

     static public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int n = nums1.length + nums2.length;
        int arr3[] = new int[n];
        int l =0;

        for(int i=0; i<nums1.length; i++)
        {
            arr3[i] = nums1[i];
        }

        for(int i=0; i<nums2.length; i++)
        {
            arr3[nums1.length + i] = nums2[i];
        }

       l=arr3.length;

       Arrays.sort(arr3);

       if(l%2==0)
       {
           int m = l/2;
           
           return (arr3[m-1] + arr3[m])/2;
           
       }
       else{
            int m = l/2;
    
           return arr3[m];
       }

       

        
    }
    
}
