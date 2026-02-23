package Searching;
import java.util.Arrays;
public class demo {
    public static void main(String[] args) {
        String name="trishant";
        char target='h';
        Srch(name,target);
    }
    public static void Srch(String name,char target)
    {
        System.out.println(name.toCharArray());
        System.out.println(Arrays.toString(name.toCharArray()));
        for(char C:name.toCharArray())
        {
            if(C == target)
            {
                System.out.println("found");
            }
        }
        for(int i=0;i<name.length();i++)
        {
            char arr[]=name.toCharArray();
            System.out.println(arr[i]);
        }
    }
}
