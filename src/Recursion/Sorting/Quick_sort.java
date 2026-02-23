package Recursion.Sorting;

import java.util.Arrays;

public class Quick_sort {
    public static void main(String[] args)
    {
        int[] arr={5,4,3,2,1};
        System.out.println(arr);
        System.out.println(Arrays.toString(arr));
        int pivot=arr.length-1;
        quicksort(arr,pivot,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }
    static void quicksort(int[] arr,int pivot,int start,int end)
    {
        if(pivot==0)
        {
        return;
        }
        if(start>end)
        {
            return;
        }

       while(arr[start]<arr[pivot])
       {
           start++;
       }
       while(arr[end]>arr[pivot])
        {
            end--;
        }
       swap(arr,start,end);
       quicksort(arr,pivot-1,0,arr.length-1 );
    }
    static void swap(int[] arr,int start,int end )
    {
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }

}
