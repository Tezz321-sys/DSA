package Recursion;

import javax.swing.*;

public class Arrays_questions {
    public static void main(String[] args) {
    //find if array is sorted or not
        int[] arr={1,2,4,7,8,9,11,12};
        sorted(arr,1);
        System.out.println(sort(arr,0));

    }
    static boolean sorted(int[] arr,int index)
    {
       if(index==arr.length)
        {
            return true;
        }
        else
        {
           return (arr[index]>arr[index-1]) && sorted(arr,index+1);

        }

    }
    static boolean sort(int[] arr,int index)
    {
        if(index==arr.length-1)
        {
           return true;
        }
        else
        {
            if(arr[index]<arr[index+1])
            {
                return sort(arr,index+1);
            }
            else
            {
                return false;
            }
        }
    }


}
