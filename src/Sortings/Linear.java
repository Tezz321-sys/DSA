package Sortings;

import java.util.Arrays;

public class Linear {
    public static void main(String[] args) {
        int[] arr={20,15,47,63,3,5,9,4,71,22,15};
        int len=arr.length;
        System.out.println(len/2);
        Linearsor(arr,len);
        System.out.println(Arrays.toString(arr));
        LinearSrc(15,len,arr);
        System.out.println(LinearSrc(15,len,arr));

        for (int j : arr) {
            System.out.println(j);
        }



    }
    static void Linearsor(int[] arr,int len)
    { int temp;
        for(int i=len;i>0;i--)
        {
            for(int j=0;j<i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

    }
    static int LinearSrc(int n,int len,int[] arr)
    {
        for(int i=0;i<len;i++)
        {
            if(n == arr[i]){
                return i;
            }
        }
        return 0;
    }

}
