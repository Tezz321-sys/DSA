package Loops;
import java.util.*;
public class NestedSwitch {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int x= input.nextInt();
        int y= input.nextInt();
        System.out.println(sum(x,y));
        int z=19;
        System.out.println(sum(x,y,z));

    }
    static public int sum(int a, int b)
    {
        int ans=a+b;
        return ans;
    }
    static public int sum(int a,int b ,int c)
    {
        int ans=a+b+c;
        return ans;
    }
}
