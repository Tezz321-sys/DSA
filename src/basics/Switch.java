import java.util.Scanner;
public class Switch {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();

//        switch (num) {
//            case 1 -> System.out.println(1);
//            case 2 -> System.out.println(2);
//            default -> System.out.println(20);
//        }

        switch(num)
        {
            case 1,2,3,4,5 -> System.out.println("Week days");
            case 6,7-> System.out.println("Weekend ");
            default -> System.out.println("invalid ");
        }


    }
}
