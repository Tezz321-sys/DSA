package Test;

public class Fib {
    public static void main(String[] args) {
        fibo(7);
    }
    static void fibo(int n)
    {
        int a=0;
        int b=1;
        for(int i=2;i<=n;i++)
        {
            int temp=b;
            b=a+b;
            a=temp;
        }
        System.out.println(b);
    }
}
