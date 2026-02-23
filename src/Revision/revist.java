package Revision;

import java.util.Arrays;

public class revist {
    public static void main(String[] args)
    {
        int[] arr={3,2,1,4,5,6,9,8,7};
       System.out.println(arr.length);
       // bubble(arr);
//        cyclic(arr);
        //selection(arr);
//        insertion(arr);
        cycle(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void selection(int[] arr)
    {
        for (int i = 0; i < arr.length-1; i++)
        {

            int max=0;
            int index=0;
            int las=arr.length-1-i;
            for (int j = 1; j <arr.length-i ; j++)
            {
                if(arr[j]>arr[max])
                {
                    max=j;
                }

            }
            swap(arr,max,las);
        }
    }
    public static void insertion(int[] arr)
    {
        for (int i = 0; i < arr.length-1; i++)
        {
            for (int j =i+1;j>0;j--)
            {
                if(arr[j]<arr[j-1])
                {
                    swap(arr,j,j-1);
                }
            }
        }

    }

public static void cycle(int[] arr)
{
   int i=0;
   while(i<arr.length)
   {
       int correctindex=arr[i]-1;
       if(arr[i]!=arr[correctindex])
       {
           swap(arr,correctindex,i);
       }
       else i++;
   }
}


    public static void cyclic(int[] arr)
    {
        int i=0;
        while(i<arr.length)
        {
            int correctindex=arr[i]-1;
            if(arr[i]!=arr[correctindex])
            {
                swap(arr,i,correctindex);
            }
            else i++;
        }
    }
    public static void swap(int[] arr,int a,int b)
    {
       int temp=arr[a] ;
       arr[a]=arr[b];
       arr[b]=temp;
    }

    public static void bubble(int[] arr)
    {
        for (int i = 0; i < arr.length ; i++)
        {
            for (int j = i+1; j <arr.length ; j++)
            {


                if(arr[i]>arr[j])
                {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }

        }
    }
}
