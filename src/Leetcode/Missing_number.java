package Leetcode;

import java.util.Arrays;

public class Missing_number {
    public static void main(String[] args)
    {
      int[] arr={7,2,1,4,5,3,9,8,0,6};
      int[] arr1={3,0,1};
      missingnum(arr1);

    }
    public static void missingnum(int[] arr)
    {
      int i=0;
      while(i<arr.length)
      {
        if(arr[i]!=i && arr[i]<arr.length)
        {
          swap(arr,i,arr[i]);
        }
        else i++;
      }
      checkmissingnum(arr);
    }
    public static void checkmissingnum(int[] arr)
    {
      int ans=arr.length;
      for (int i = 0; i <arr.length ; i++)
      {
        if(arr[i]!=i)
        {
          ans=i;
        }

      }

      System.out.println(ans);
    }


    public static void swap(int arr[],int first,int second)
    {
      int temp=arr[first]; // t=arr[0] =7
      arr[first]=arr[second]; //arr[0]=arr[7]= 7=8
      arr[second]=temp;//arr[7]=t;  =arr[]
    }
}
