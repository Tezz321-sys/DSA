package Recursion.Sorting;

import java.util.Arrays;

public class Bubble {
    public static void main(String[] args)
    {
        int[] arr={4,6,7,1,2,5,9,1,3,5,8,11};
        System.out.println(Arrays.toString(arr));
//        Bsort(arr,arr.length-1,0);
//        System.out.println(Arrays.toString(arr));
        bubble(arr,arr.length-1,0);
        System.out.println(Arrays.toString(arr));

    }
    static void Bsort(int[] arr,int r,int c)
    {
     if(r==0)
     {return;
     }
     if(c<r)
     {
         if(arr[c]>arr[c+1])
         {
             swap(arr,c,c+1);
         }
         Bsort(arr,r,c+1);
     }
     else
     {
         Bsort(arr,r-1,0);
     }
    }
    static void bubble(int[] arr,int r,int c)
    {
        if(r==0)
        {
            return;
        }

            if(c<r)
            {
                if(arr[c]>arr[c+1])
                {
                    swap(arr,c,c+1);
                }
                bubble(arr,r,c+1);
            }
        else {
                bubble(arr, r - 1, 0);
            }
    }


    static void swap(int[] arr,int index,int index1)
    {
        int temp=arr[index];
        arr[index]=arr[index1];
        arr[index1]=temp;
    }
}
