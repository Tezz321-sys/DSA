package Pattern;
import java.util.Arrays;
import java.util.Scanner;
public class astric {
    public static void main(String[] args)
    {
//        Scanner inp=new Scanner(System.in);
//        System.out.println("Enter pattern number from 1 to 30");
//        int num=inp.nextInt();
//        System.out.println("enter number of rows");
//        int rows=inp.nextInt();
        Pattern(5,4);
//        for (int i = 0; i <5 ; i++)
//        {
//          Pattern(i,4);
//            System.out.println();
//        }
//        System.out.println("enter name ");
//        String choose=inp.next();
//        System.out.println(choose);

    }
    static void Pattern(int choose,int rows)
    {
        switch (choose) {
            case 1:
                for (int i = 0; i < rows; i++)
                {
                    for (int j = 0; j < rows; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;

            case 2:
                for (int i = 1; i <= rows; i++) {
                    for (int j = 0; j <= i; j++) {
                        System.out.print("* ");

                    }
                    System.out.println();
                }
                break;
            case 3:
                for (int i = 0; i < rows; i++) {
                    for (int j = rows - i; j > 0; j--) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
                break;
            case 4:
                for (int i = rows; i > 0; i--) {
                    for (int j = 1; j <= rows - i; j++) {
                        System.out.print(j);
                    }
                    System.out.println();
                }
                break;
            case 5:
                for (int i = rows; i >= 0; i--) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print(j);
                    }
                    System.out.println();
                }
                break;
            case 6:
                for (int i = 0; i < rows; i++)
                {
                    
                }
        }

    }
}
