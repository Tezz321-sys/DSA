package Functions;
import java.util.*;


public class Test {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int[] arr={11,54,87,98,65,5};
        System.out.println(Arrays.toString(arr));
        change(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void change(int[] arr)
    {
        arr[0]=514;

    }
}
