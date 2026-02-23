package Sortings;

import java.util.Arrays;

public class Cycle {
    public static void main(String[] args) {
        int[] arr = {7,2,0,9,3,1,4,6,5,10,12,11,};
        //Cyclic(arr);
        //System.out.println(Arrays.toString(arr));
       // int[] arr={0,3,2,1};
        missingNumber(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void Cyclic(int[] arr)
    {
        int i=0;
        while(i<arr.length)
        {
            int Correct=arr[i]-1;

            if(arr[i] != arr[Correct])
            {
                swap(i,Correct,arr);
            }

            else
            {
                i++;
            }
        }
    }
    public static void swap(int x,int y,int[] arr)
    {
        int temp=arr[x];
        arr[x]=arr[y];
        arr[y]=temp;
    }

    public static void missingNumber(int[] nums) {

            int i=0;
            while(i<nums.length)
            {
                int correct=i;
                if(nums[i]<nums.length  && nums[i]!=correct)
                {
                    int temp=nums[i];
                    nums[i]=nums[temp];
                    nums[temp]=temp;
                }
                else
                {
                    i++;
                }

            }

        }

    }



