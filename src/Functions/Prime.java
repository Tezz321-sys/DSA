package Functions;
import java.util.*;
public class Prime {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        boolean ans=prime(n);
        System.out.println(ans);
    }
    public static boolean prime(int n)
    {
        if(n==1)
        {
            return false;
        }
        for(int i=2; i<n;i++)
        {
            if(n%i==0)
            {
                return false;
            }
        }
        return true;

    }
}
