package Leetcode;

import java.util.Arrays;

public class new_1480 {
    public static void main(String[] args)
    {
        int[] nums = {1,2,3,4};
        System.out.println(runningSum(nums));
        System.out.println(Arrays.toString(runningSum(nums)));

    }



        public static int[] runningSum(int[] nums)
        {

            int[] ans=new int[nums.length] ;
            for(int i=0;i<nums.length;i++)
            {
                int temp=0;
                for(int j=0;j<i+1;j++)
                {
                    temp=temp+nums[j];
                }
                ans[i]=temp;
            }
            return ans;
        }


}
