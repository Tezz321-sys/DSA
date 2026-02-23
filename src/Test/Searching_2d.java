package Test;

import java.util.Arrays;

public class Searching_2d {
    public static void main(String[] args) {
        int[][] arr={
                {14,52,2}
                ,{15,6,23,17}
                ,{18,22,36,45,9}};
        int target=5;
        int[] ans=find(arr,target);
        System.out.println(Arrays.toString(ans));
        if(ans[0]!=-1) {
            System.out.println(arr[ans[0]][ans[1]]);
        }
//        int[]arr1={15,55,56,4};
//        System.out.println(arr1.length);
    }
    public static int[] find(int[][] arr,int target)
    {
        int[] ans=new int[2];
        int row=arr.length;
//        System.out.println(row);
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(target==arr[i][j])
                { ans[0]=i;
                    ans[1]=j;
                    return ans ;
                }

            }
        }
        ans[0]=-1;
        ans[1]=-1;
        return ans;
    }
}
