package Revision;

public class first_recursion {
    public static void main(String[] args)
    {
        int ans=fibbo(6);
        // 0 1 1 2 3 5
        System.out.println(ans);
    }
    public static int fibbo(int n)
    {
        if(n==0 || n==1)
        {
            return n;
        }
        else
            return fibbo(n-1)+fibbo(n-2);
    }
}
