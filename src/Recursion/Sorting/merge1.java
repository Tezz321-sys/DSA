package Recursion.Sorting;

import java.util.Arrays;

public class merge1 {
    public static void main(String[] args)
    {
        int[] arr={5,6,1,2,9,4,7,8,3};
        int [] ans =mergesor(arr);
        System.out.println(Arrays.toString(ans));
    }
    static int[] mergesor(int[] arr)
    {
        if(arr.length==1)
        {
            return arr;
        }
        int mid=arr.length/2;
        int[] left=mergesor(Arrays.copyOfRange(arr,0,mid));
        int[] right=mergesor(Arrays.copyOfRange(arr,mid,arr.length));

        return merg(left,right);
    }
    static int[] merg(int[] first,int[] second)
    {
        int[] mix=new int[first.length+second.length];
        int i=0;
        int j=0;
        int k=0;
        while(i< first.length && j<second.length)
        {
            if(first[i]<second[j])
            {
               mix[k]=first[i];
               i++;
               k++;
            }
            else
            {
                mix[k]=second[j];

                        j++;
                        k++;

            }
        }
        while(i<first.length)
        {
            mix[k]=first[i];
            i++;
            k++;
        }
        while (j<second.length)
        {
            mix[k]=second[j];
            j++;
            k++;
        }
        return mix;
        }
}
