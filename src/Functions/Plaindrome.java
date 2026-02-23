package Functions;

public class Plaindrome {
    public static void main(String[] args) {
        pali(325);
    }
    public static void pali(int n)
    {
        int div=0;
        int ans=0;
        while(n!=0)
        {
            div=n%10;
            ans=ans*10+div;
            n=n/10;
        }
        System.out.println(ans);
    }
}
