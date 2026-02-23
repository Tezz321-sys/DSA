package Recursion;

public class DigitSum {
    public static void main(String[] args)
    {
      int ans=sum(130000742);
      System.out.println(ans);
    }
    public static int sum(int n)
    {
      int rem=n;
      if(rem==0)
      {
        return 0;
      }
      else
      {
        rem=n/10;
        return (n%10)+sum(rem);
      }
    }
}
