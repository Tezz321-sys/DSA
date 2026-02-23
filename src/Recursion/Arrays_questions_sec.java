package Recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class Arrays_questions_sec {
    public static void main(String[] args) {
        //find if array is sorted or not
        int[] arr = {1, 2, 4, 7, 8, 7, 11, 12};
//        int ans=srch(arr,7,0);
//        System.out.println(ans);


    }

    public static int srch(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        } else if (arr[index] == target) {
            return index;
        } else {
            return srch(arr, target, ++index);
        }

    }





}
