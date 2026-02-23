import java.util.Scanner;
public class Inputs {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        //String type
        System.out.println("Enter name ");
        String name=input.nextLine();
        System.out.println(name);

        //integer type
        System.out.println("Enter age ");
        int age=input.nextInt();
        System.out.println(age);
        System.out.println("Enter boolean ");

        boolean IsTrue=input.nextBoolean();
        System.out.println(IsTrue);

        //other types are
        /*
        nextLong();
        nextDouble();
        nextBoolean
         */
    }
}
