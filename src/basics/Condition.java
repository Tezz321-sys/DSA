import java.util.Scanner;
public class Condition {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter age: ");
        int age=input.nextInt();
        if(age>=18 && age<=45)
        {
            System.out.println("Adult");
        } else if (age>45) {
            System.out.println("ur are a senior citizen");

        } else{
            System.out.println("not adult");
        }

    }
}
