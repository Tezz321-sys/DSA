package Recursion.Sorting.practise;
import java.util.Arrays;
public class kwick_sort {
    public static void main(String[] args) {
        int[]  arr={5,4,3,2,1};
        System.out.println(Arrays.toString(arr));
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }
    static void sort(int[] arr,int s,int e)
    {
        if(s>e)
        {
            return;
        }
        int high=e;
        int low=s;

        int m=s+(e-s)/2;
        int pivot=arr[m];
        while(s<=e)
        {
            while(arr[s]<pivot)
            {
                s++;
            }
            while (arr[e]>pivot)
            {
            e--;
            }
            if(e>=s) {
                swap(arr, s, e);
                s++;
                e--;
            }
        }
        sort(arr,low,e);
        sort(arr,s,high);
    }
    static void swap(int[] arr,int a,int b)
    {
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;}
}
