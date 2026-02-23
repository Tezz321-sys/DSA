package Recursion;

public class Fibonacci {
    public static void main(String[] args)
    {
        fibbo(7);
        System.out.println(fibbo(6));
    }
    public static long fibbo(int n)
    {
        if(n<2)
        {
            return n;
        }

        return fibbo(n-1)+fibbo(n-2);

    }
}
