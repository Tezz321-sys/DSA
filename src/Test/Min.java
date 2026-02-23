package Test;

public class Min {
    public static void main(String[] args) {
        int[][] arr={
                {14,52,2}
                ,{15,6,23,17}
                ,{18,22,36,45,9}};

        int ans=find(arr);
        System.out.println(ans);
    }
    public static int find(int[][] arr)
    {
        if(arr.length==0 )
        {
            System.out.println("Arrays empty");
            return -99;
        }
        int min=arr[0][0];
        for(int row=0;row<arr.length;row++)
        {
            for(int col=0;col<arr[row].length;col++)
            {
                if(min>arr[row][col])
                {
                    min=arr[row][col];
                }

            }
        } return min;
    }
}
