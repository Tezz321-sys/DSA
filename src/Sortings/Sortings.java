package Sortings;

import java.util.Arrays;

public class Sortings {
    public static void main(String[] args) 
    {
        int[] arr={14,52,47,3,25,16,95,78};
//        Selection(arr);
        bubble(arr);
        // Insertion(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void Selection(int[] arr)
    {
        for (int i = 0; i < arr.length-1; i++)
        {
            int max=0;
            int end=arr.length-1-i;
            for (int j = 1; j <end ; j++)
            {
              if(arr[j]>arr[max])
              {
                  max=j; }
            }
            swap(arr,max,end);
        }
    }

    public static void Insertion(int[] arr)
    {
        for (int i = 0; i <arr.length-1 ; i++)
        {
         for(int j=i+1;j>0;j--)
         {
             if(arr[j-1]>arr[j])
             {
              swap(arr,j,j-1);
             }
             else break;
             }
        }
    }

public static void bubble(int[] arr)
{
    for (int i = 0; i <arr.length-1 ; i++)
    {
        boolean swapped=false;
        for (int j = 0; j <arr.length-1-i ; j++)
        {
        if(arr[j]>arr[j+1])
        {
            swap(arr,j,j+1);
            swapped=true;
        }
        }
        if(!swapped)
        {
            break;
        }

    }
}
public static void swap(int[] arr,int first,int second)
{
    int temp=arr[first];
    arr[first]=arr[second];
    arr[second]=temp;
}
}

