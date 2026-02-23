package Recursion;

public class Digitproduct {
    public static void main(String[] args)
    {
      int ans=sum(2423);
      System.out.println(ans);
    }
    public static int sum(int n)
    {
        int rem=n%10;
        int div=n;
        if(div==0)
        {
            return 1;
        }
        else if (rem==0)
        {

            div=n/10;
            return 1*sum(div);

        }
        else
        {
            div=n/10;
            return rem*sum(div);
        }
    }
}
