package Importants;
import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int rep=input.nextInt();
        int count=0;

        while(n!=0)
        {
            int div=n%10;
            n=n/10;
            if(div==rep)
            {
                count++;
            }

        }
        System.out.println(count);
    }
}
