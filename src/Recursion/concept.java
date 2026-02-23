package Recursion;

public class concept {
    public static void main(String[] args)
    {
//fun(5);
int ans=revv(134501,0);
//        System.out.println(134501);
//        System.out.println(ans);
//        System.out.println(palin(1310));

        System.out.println(zero(102040450,0));
        System.out.println(zeroo(01012005));



    }
    public static int rev(int n,int sum)
    {
//        System.out.println(rem);

        if(n==0)
        {
            return sum;
        }
        else
        {
            int rem=n%10;
            sum=sum*10+rem;
            return rev(n/10,sum);
        }
    }
     static boolean palin(int n)
    {
        return n==revv(n,0);
    }
    static int zero(int n,int sum)
    {

        if(n==0)
        {
            return sum;
        }
        else
        {
            int div=n%10;
           if(div==0)
           {
               sum=sum+1;
           }
           return zero(n/10,sum);
        }
    }
    public static int zeroo(int n)
    {
        if(n==0)
        {
            return 1;
        }
        else
            return (n%10==0?1:0)+zeroo(n/10);
        //pro tips

    }


    public static int revv(int n,int sum)
    {
        int rem=n%10;
        if(n==0)
        {
            return sum;
        }
        else
        {
            sum=sum*10+rem;
            return revv(n/10,sum);
        }

    }
//    public static void fun(int n)
//    {
//        if(n == 0)
//        {
//            return;
//        }
//        System.out.println(n);
//        //fun(n--); infinte loop
//        fun(--n);
//    }
}

