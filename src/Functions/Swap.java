package Functions;
import java.util.*;
public class Swap {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num1=input.nextInt();
        int num2=input.nextInt();
        System.out.println(num1);
        System.out.println(num2);
        swap(num1,num2);



    }
    public static void swap(int a,int b)
    {
        int temp=b;
        b=a;
        a=temp;
        System.out.println(a);
        System.out.println(b);
    }
}
