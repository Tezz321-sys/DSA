package Pattern;

import java.util.Scanner;


public class Patterns {
    public static void main(String[] args)
    {
//      Scanner in=new Scanner(System.in);
//      System.out.println("enter no of rows ");
//      int rows=in.nextInt();
//      System.out.println("enter col ");
//      int col=in.nextInt();
//      System.out.println("enter no of pattern ");
//      int choice =in.nextInt();
//      pattern(rows,col,choice);
      pattern(5,6);

      }
    public static void pattern(int rows,int choice)
    {
      int col=4;
      switch (choice) {
        case 1:
          for (int i = 0; i < rows; i++)
          {
            for (int j = 0; j <rows ; j++)
            {
              System.out.print("*");
            }
            System.out.println();
          }
          break;
        case 2:
          for (int i = 0; i <rows ; i++)
          {
            for (int j = 0; j <=i; j++) {
              System.out.print(" * ");

            }
            System.out.println();
          }
          break;
        case 3:
          for (int i = 1; i <=rows ; i++)
          {
            for (int j = 1; j <=i ; j++)
            {
              System.out.print(j);
            }
            System.out.println();
          }
          break;
        case 4:
          for (int i = 0; i <rows; i++)
          {
            for (int j = 1; j <=col-i; j++)
            {
              System.out.print(j);
            }
            System.out.println();
          }
          break;
        case 5:
          for (int i = 0; i <rows; i++)
          {
            for (int j = 1; j <=col-i; j++)
            {
              System.out.print("*");
            }
            System.out.println();
          }
          break;
        case 6:
          for (int i = 0; i <rows*2 ; i++)
          {
          int total=i<=rows?i:2*rows-i;
            for (int j = 0; j < total; j++)
            {
              System.out.print("*");
            }
            System.out.println();
          }

          break;

        default:
          System.out.println("hello");
      }
    }
}
