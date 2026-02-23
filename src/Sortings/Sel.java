package Sortings;

public class Sel {
    public static void main(String[] args) {
        int[] arr={12,54,64,91,452,21};
        sel(arr);

    }
    public static void sel(int[] arr)
    {

        for(int i =0;i<arr.length-1;i++)
        {  int max=0;
            for (int j = 1; j <arr.length-1-i ; j++)
            {
              if(arr[j]<arr[max])
              {
                   max=j;
              }
            }
            swap(arr.length-1-i,arr,max);

        }

    }
    public static void swap(int end,int[] arr,int max)
    {
        int temp=arr[max];
        arr[max]=arr[end];
        arr[end]=temp;
    }
}
