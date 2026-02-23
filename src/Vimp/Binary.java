package Vimp;
import java.util.*;

public class Binary {
    public static void main(String[] args) {
        Scanner inp=new Scanner(System.in);
        int[] arr={2,3,4,9,14,16,18};
        inp.close();
        int target=15;

           System.out.println(Ceil(arr,target));
        System.out.println(Floor(arr,target));

       //program to find celing of given target if number not present
//       int ans =Ceil(arr,target);

    }
    public static int Ceil(int[] arr,int target)
    {
        int start=0;
        int end =arr.length-1;
        int mid=0;


         while (start<=end)
         {
             mid=start+(end-start)/2;
             if(arr[mid]==target)
             {
                 return target;
             }
             if(target>arr[mid])
             {
                 start=mid+1;

             }
             if(arr[mid]>target)
             {
                 end=mid-1;
             }

        }
 return arr[start];
     }


    public static int Floor(int[] arr,int target)
    {
        int start=0;
        int end =arr.length-1;
        int mid=0;


        while (start<=end)
        {
            mid=start+(end-start)/2;
            if(arr[mid]==target)
            {
                return target;
            }
            if(target>arr[mid])
            {
                start=mid+1;

            }
            if(arr[mid]>target)
            {
                end=mid-1;
            }

        }
        return arr[end];
    }
}
