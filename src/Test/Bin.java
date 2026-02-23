package Test;

public class Bin {
    public static void main(String[] args) {
      int[] arr={18,124,9,66,7896,4455};
        System.out.println();
      int ans=Count(arr);
        System.out.println(ans);
    }
    static int Count(int[] arr)
    {
        int count=0;
        for(int i:arr)
        {
            if(even(i)==true)
            {
                count++;
            }
        }

        return count;
    }
    static boolean even(int n)
    {   int div=0;
        int num=0;
        while(n!=0)
        {

           n=n/10;

           num++;

        }
        return num%2==0;
    }
}
