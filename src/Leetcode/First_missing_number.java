package Leetcode;

import java.util.Arrays;

public class First_missing_number {
    public static void main(String[] args)
    {
        int[] arr={-1,1,3,4};
        CycSor(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void CycSor(int[] nums)
    {
        int i=0;
        while(i<nums.length)
        {
           int Ci=nums[i];
            if(nums[Ci]>=0 && nums[i]!= nums[Ci] && nums[i]>=0) {

                int temp = nums[i];
                nums[i] = nums[Ci];
                nums[Ci] = temp;
            }
               else
            {
                i++;
            }

        }
    }

}
