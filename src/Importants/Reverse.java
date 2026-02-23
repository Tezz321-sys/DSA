package Importants;

import java.util.*;

public class Reverse {
    public static void main(String[] args) {
      Scanner input=new Scanner(System.in);
      System.out.println("Enter num");
      int num=input.nextInt();
      int ans=0;
      while(num >0)
      {
          int rem=num%10;
          num/=10;
          ans=ans*10+rem;
      }
        System.out.println(ans);
    }
}
