package Revision;

import java.util.Arrays;

public class array_return_func {
    public static void main(String[] args)
    {
      int[] arr={1,2,2,4};
      sort(arr);
      System.out.println(Arrays.toString(sort(arr)));
    }
    public static int[] sort(int[] arr)
    {
      int i=0;
      while(i<arr.length)
      { int correct=arr[i]-1;
        if(arr[i]!=arr[correct])
        {
          int temp=arr[i];
          arr[i]=arr[correct];
          arr[correct]=temp;
        }
        else i++;
      }
        for (int j = 0; j <arr.length ; j++)
        {
          if(arr[j]!=j+1)
          {
           return new int[] {arr[j],j+1};
          }
        }

      return new int[] {-1,-1};
    }
}
