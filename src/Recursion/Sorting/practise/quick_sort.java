package Recursion.Sorting.practise;
import java.util.Arrays;
public class quick_sort {
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1,5};
        quick_sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void quick_sort(int[] arr,int start,int last)
    {
        int pivot =last;
        if(last==0)
        {return;}
        if(start>last)
        {
          return;
        }
        else
        {
            while (arr[start]<arr[pivot])
            {
                start++;
            }
            while (arr[last]>arr[pivot])
            {
                last--;
            }
            swap(arr,start,last);
        }
        quick_sort(arr,0,last-1);
    }
    static void swap(int[] arr,int first,int second)
    {
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
}
