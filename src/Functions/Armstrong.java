package Functions;
import java.util.*;
public class Armstrong {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        Arms(n);


    }
    public static void Arms(int n)
    {
        int div=0;
        int arm=0;
        while(n!=0)
        {
            div=n%10;
            n=n/10;
            arm=div*div*div+arm;



        }
        System.out.println(arm);
    }
}
