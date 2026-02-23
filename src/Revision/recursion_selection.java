package Revision;
import java.util.Arrays;
public class recursion_selection {
    public static void main(String[] args)
    {
        int[] arr={8,9,1,3,2,4,5,6,7};
        selc(arr,0,arr.length-1,0);
        System.out.println(Arrays.toString(arr));
    }
    static void selc(int[] arr,int start,int end,int max)
    {
       if(end==0)
       {return;}
       if(start<=end)
       {
           if(arr[start]>arr[max])
           {
               max=start;
           }
           selc(arr,start+1,end,max);
       }
       else
       {
           swap(arr,max,end);
           selc(arr,0,end-1,0);
       }

    }
    static void swap(int[] arr,int max,int end)
    {
        int temp=arr[max];
        arr[max]=arr[end];
        arr[end]=temp;
    }
}
