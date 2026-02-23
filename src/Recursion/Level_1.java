package Recursion;

public class Level_1 {
    public static void main(String[] args)
    {
//      rec(5);
//        int[] arr={1,13,24,36,48,57,69,67,78,98,99};
//      bin(arr,13,0,arr.length);
//      table(2,1);
//        System.out.println(factorial(5));
        System.out.println(sum(134022));
    }
     public static int factorial(int n)
     {
         // 5!=5*4!
         //4!=4*3!
         //3!=3*2!
         //2!=2*1!
         //1!=1
         if(n==1)
         {
             return 1;
         }
         else
         {
             return n*factorial(n-1);
         }
     }
     public static int sum(int n)
     {
         int div=n%10;
         int rem=n;
         if(rem==0)
         {
             return 0;
         }
         else
         {
             rem=n/10;
             return div+sum(rem);
         }
     }

    public static void rec(int n)
    {
     if(n<1)
     {
         System.out.println();
     }
     else
     {
         System.out.println(n);
         rec(n - 1);
         System.out.println(n);
     }
    }
    public static void table(int n,int index)
    {
        if(index<11)
        {
            System.out.println(index*n);
            table(n,index+1);
        }

    }



}
