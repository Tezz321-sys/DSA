package Importants;

public class Max_wealth {
    public static void main(String[] args) {
        int[][] arr={
                {10,21,36},
                {14,59,78,32}
        };
        System.out.println(Max(arr));
        int sum=0;
        for(int[] j:arr)
        {
           for(int k:j)
           {
               sum=k+sum;
           }
        }
        System.out.println(sum);
    }
    static int Max(int[][] arr)
    {int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                sum=sum+arr[i][j];
            }
        }
        return sum;
    }
}
