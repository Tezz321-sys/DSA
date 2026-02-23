package Revision;
import java.util.Arrays;

public class Bubblesort {
    public static void main(String[] args)
    {
        int[] arr={7,3,4,6,2,1,8,9,5};
        System.out.println(Arrays.toString(arr));
        buuble(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
 static void buuble(int[] arr,int start,int end)
 {
     if(end==0)
     {
         return;
     }
     if(end>start)
     {
         if (arr[start] > arr[start + 1])
         {
             swap(arr, start, start + 1);
         }
         buuble(arr, start+1, end);
     }
     buuble(arr,start,end-1);

 }
 static void swap(int[] arr,int a,int b)
 {
     int temp=arr[a];
     arr[a]=arr[b];
     arr[b]=temp;
 }
}
