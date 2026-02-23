package Importants;
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number for fibonacci series: ");
        int num = input.nextInt();
        //System.out.println(num);
        int a=0;
        int b=1;
        int count=2;
        while(count<=num)
        {
            int temp=b;
            b=a+b;
            a=temp;
            count++;

        }

        System.out.println(b);
    }
}