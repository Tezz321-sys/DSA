package Functions;

public class IsArms {
    public static void main(String[] args) {
//      System.out.println(IsArmstrong(153));
      for(int i=100;i<=1000;i++)
      {
        if(IsArmstrong(i)==true)
        {
          System.out.print(i+" ");
        }
      }
    }
    public static boolean IsArmstrong(int n)
    {int original=n;
      int div=0;
      int num=0;
      while(n!=0)
      {
        div=n%10;
        num=div*div*div+num;
        n=n/10;
      }
      return original==num;
    }
}
