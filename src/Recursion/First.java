package Recursion;

public class First {
    public static void main(String[] args)
    {
        int i=5;
//        System.out.println( 0+1+1+2+3);
       // message(7);
        int ans=fib(7);
        System.out.println(fib(4));
    }
    public static int fib(int n)
    {
        if(n<2)
        {
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
    /*
      */
    public static void message(int n)
    {
        if(n>0)
        {
        System.out.println(n);
        message(n-1);
        }
        else return;

    }

}
