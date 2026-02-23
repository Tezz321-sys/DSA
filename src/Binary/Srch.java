package Binary;
import java.util.*;


public class Srch {
    public static void main(String[] args) {
        int[] arrr={54,55,98,78,20,6,48,4};
        System.out.println(arrr.length);
        System.out.println(Arrays.toString(arrr));
//
        src(arrr,6);
        System.out.println(src(arrr,6));
       }

    public static int src(int[] arr,int target)
    {
        int start=0;
        int end=arr.length-1;


        while(start<=end)
        {
            int mid =start+(end-start)/2;
            if(arr[mid]>target)
            {
                end=mid-1;

            }
            else if(arr[mid]<target)
            {
                start=mid+1;

            }
            else
                return mid;
        }
        return -1;
    }
}

