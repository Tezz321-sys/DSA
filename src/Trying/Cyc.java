package Trying;

import java.util.Arrays;
//1 to n
public class Cyc {
    public static void main(String[] args) {
        int[] arr={4,8,6,2,3,1,5,7,2};
        Cyclic(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void Cyclic(int[] arr)
    {
        for (int i = 0; i < arr.length; i++)
        {
            while(arr[i]!=i+1)
            {   int ind=arr[i]-1;
                if(ind<i)
                {
                    i++;
                }
                else {
                    int temp = arr[ind];
                    arr[ind] = arr[i];
                    arr[i] = temp;
                }
            }

        }
    }
}
