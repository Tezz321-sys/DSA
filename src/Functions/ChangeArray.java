package Functions;
import java.util.*;

public class ChangeArray {
    public static void main(String[] args) {
        Scanner inp=new Scanner(System.in);
//        int[] arr={20,14,7,5,26,84};
//        System.out.println(Arrays.toString(arr));
//        change(arr);
//        System.out.println(Arrays.toString(arr));
        char chr='a';
        System.out.println(chr);
        change(chr);
        System.out.println(chr);
    }
   public static void change(int[] nums)
   {
       nums[0]=14;
   }
   public static void change(char x)
   {
       x='x';
       System.out.println(x);
   }
}
