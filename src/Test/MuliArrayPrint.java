package Test;

import java.util.Arrays;

public class MuliArrayPrint {//multi array search too
    public static void main(String[] args) {
      int[][] arr={
              {14,52,2}
              ,{15,6,23,17}
              ,{18,22,36,45,99}};
               int target=633;
               src(arr,target);
        System.out.println(Arrays.toString(src(arr,target)));
        System.out.println(Max(arr));
    }



    public static int Max(int[][] arr)
    {
        int max=arr[0][0];
        for(int[] row:arr)
        {
            for(int col:row)
            {
                if(max<col)
                {
                    max=col;
                }
            }
        }
        return max;
    }













    public static int[] src(int[][] arr,int target)
    {

        for(int row=0;row<arr.length;row++)
        {
            for(int col=0;col<arr[row].length;col++)
            {
                if(arr[row][col]==target)
                {

                    return new int[]{row,col};
            }
            }
        }

        return new int[]{-1,-1};
    }

}
