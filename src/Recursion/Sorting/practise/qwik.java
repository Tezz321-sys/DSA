package Recursion.Sorting.practise;
import java.util.Arrays;
public class qwik {
    public static void main(String[] args)
    {
        int[] arr={7,8,2,1,4,5,3,6,9};
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }
    static void sort(int[] arr,int start,int end)
    {
        if(start>=end)
        {
        return;
    }
        int low=start;
        int high=end;

        int pivot=arr[start+(end-start)/2];


        while(start<=end)
        {
            while(arr[start]<pivot)
            {
                start++;
            }
            while(arr[end]>pivot)
            {
                end--;
            }
            if(start<=end)
            {
                swap(arr,start,end);
                start++;
                end--;
            }
        }
        sort(arr,low,end);
        sort(arr,start,high);
    }
    static void swap(int[]arr,int a,int b)
    {int temp=arr[a];
    arr[a]=arr[b];
    arr[b]=temp;}

}
