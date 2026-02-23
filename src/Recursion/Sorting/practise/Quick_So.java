package Recursion.Sorting.practise;
import java.util.Arrays;
public class Quick_So {
    public static void main(String[] args)
    {
        int[] arr={9,8,7,6,5,4,1,2,3};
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

        int m=start+(end-start)/2;
        int pivot=arr[m];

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
    static void swap(int[] arr,int num1,int num2)
    {
        int temp=arr[num1];
        arr[num1]=arr[num2];
        arr[num2]=temp;
    }
}
