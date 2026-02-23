package Functions;
import java.util.*;

public class Changeing {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter name ");
        String name=input.nextLine();
        change(name);
        System.out.println(name);
        System.out.println(change(name));
    }
     public static String change(String naam)
    {
         naam="Tezz";
         return naam;

    }
}
