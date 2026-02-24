package Recursion.Subset_subsequences_strings;
import java.util.Arrays;
public class Test_quick {
    public static void main(String[] args) {
        int[] arr={7,3,1,2,4,6,9,5,8};
        System.out.println(arr.length);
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
        int mid=start+(end-start)/2;
        int pivot=arr[mid];
        while(start<=end)
        {
            while(pivot>arr[start])
            {
                start++;
            }
            while (pivot<arr[end])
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
    {
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}
