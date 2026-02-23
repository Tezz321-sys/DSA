package Functions;
import java.util.*;
public class IsPalindrome {
    public static void main(String[] args) {
      Scanner input=new Scanner(System.in);
//      int n=input.nextInt();
//      System.out.println(Ispalind(n));
      for(int i=100;i<=150;i++)
      {
          if(Ispalind(i)==true)
          {
              System.out.print(i+" ");
          }
      }
    }
    public static boolean Ispalind(int n)
    {int original=n;
      int div=0;
      int sum=0;
      while(n!=0)
      {
        div=n%10;
        sum=sum*10+div;
        n=n/10;

      }
      return sum==original;
    }
}
