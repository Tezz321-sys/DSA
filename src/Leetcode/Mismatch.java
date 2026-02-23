package Leetcode;

import java.util.Arrays;

public class Mismatch {
    public static void main(String[] args) {
        int[] arr={1,1};
        mismatch(arr);

        System.out.println(Arrays.toString(mismatch(arr)));
    }
    public static int[] mismatch(int[] nums)
    {
        int i=0;
        while(i<nums.length)
        {
            int correctindex=nums[i]-1;
           if(nums[i]!=nums[correctindex])
           {
               swap(nums,i,correctindex);
           }
           else i++;
        }
        for (int j = 0; j < nums.length; j++)
        {
          if(nums[j]!=j+1)
          {
              return new int[] {nums[j],j+1};
          }
        }
        return new int[] {-1,-1};
    }
    public static void swap(int[] nums,int a,int b)
    {
        int temp=nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
    }
}
