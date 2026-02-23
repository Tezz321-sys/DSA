package Revision;

import java.util.Arrays;

public class selection {
    public static void main(String[] args)
    {
      int[] arr={13,45,4,89,54,6,74,98,5,22,6,2};
      System.out.println(Arrays.toString(arr));
      System.out.println(arr.length);
      sort(arr);
      System.out.println(Arrays.toString(arr));

    }
    public static void sort(int[] arr)
    {
      for (int i = 0; i <arr.length ; i++)
      {
        int end=arr.length-i-1;
        int max=0;
        for (int j = 1; j < arr.length-i; j++)
        {
        if(arr[j]>arr[max])
        {
          max=j;
        }
        }
        swap(arr,max,end);

      }

    }
    public static void swap(int[] arr,int max,int end)
    {
      int temp=arr[max];
      arr[max]=arr[end];
      arr[end]=temp;
    }
}