package Recursion;

public class Pattern {
    public static void main(String[] args)
    {
        pattern2(5,0);

    }
   static void pattern(int n)
   {
       if(n==0)
       {
           return;
       }
       for (int i = 0; i <n ; i++)
       {
           System.out.print("*");
       }
       System.out.println();
       pattern(n-1);
   }
   static void pattern1(int row,int col)
   {
       if(row==0)
       {
           return;
       }
      if(row>col)
      {
          System.out.print("*");
          pattern1(row,col+1);
      }
      else {
          System.out.println();
          pattern1(row - 1, 0);
      }
   }
   static void pattern2(int row,int col)
   {
        if(row==0)
        {
            return;
        }
        if(row>col)
        {
            pattern2(row,col+1);
            System.out.print(" * ");
        }
        else {
            pattern2(row -1, 0);
            if(row>1) {
                System.out.println();
            }
        }
   }

}
