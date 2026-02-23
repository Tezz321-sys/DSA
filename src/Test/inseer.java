package Sortings;

import java.util.Arrays;

public class inseer {
    public static void main(String[] args) {
        int[] arr = {14, 39, 12, 74, 52};
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void insertionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++)
        {
            for (int j = i+1; j>0 ; j--)
            {
                System.out.print(j);
                System.out.print(j-1);
                System.out.println();
                if(arr[j]<arr[j-1])
                {
                    int temp=arr[j-1];
                    arr[j-1]=arr[j];
                    arr[j]=temp;

                }

                else
                    break;
            }
        }
    }
}
