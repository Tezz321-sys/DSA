package Loops;
import java.util.*;

public class Largest {
    public static void main(String[] args) {
      Scanner input=new Scanner(System.in);
      int a=input.nextInt();
      int b=input.nextInt();
      int c=input.nextInt();
//      int max=a;
//      if(max<b)
//      {
//        max=b;
//      }
//      if(max<c)
//      {
//        max=c;
//      }
//      System.out.println(max);



//      int maxi=Math.max(a,b);
//      int maxi2=Math.max(maxi,c);
//      System.out.println(maxi2);

      int maxx=Math.max(c,Math.max(a,b));
      System.out.println(maxx);





//      int num1=input.nextInt();
//      System.out.println("Enter num2 ");
//      int num2=input.nextInt();
//      System.out.println("Enter num3 ");
//      int num3=input.nextInt();
//
//      if(num1>num2 && num1>num3)
//      {
//        System.out.println("num1 is biggest");
//      }
//      else if (num2>num1 && num2>num3) {
//        System.out.println("nume2 is biggest");
//
//      }
//      else{
//        System.out.println(num3);
//      }


    }
}
