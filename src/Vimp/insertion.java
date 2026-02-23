package Vimp;

import java.util.Arrays;

public class insertion {
    public static void main(String[] args)
    {
        int[] arr={45,2,31,68,79,45};
        System.out.println(Arrays.toString(arr));
        sor(arr);
    }
    static public void sor(int[] arr)
    {
        for (int i = 0; i <arr.length-1 ; i++)
        {
          for(int j=i+1;j>0;j--)
          {
              if(arr[j-1]>arr[j])
              {
                  int temp=arr[j-1];
                  arr[j-1]=arr[j];
                  arr[j]=temp;
              }
              else break;
          }
        }
        System.out.println(Arrays.toString(arr));
    }
}
