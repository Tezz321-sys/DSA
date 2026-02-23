import java.util.Arrays;

public class OverLoading //same func name with different return type or arguments
{
    public static void main(String[] args) {
        fun("hii");
        fun(1,230);
        fun(2,4,5,6);
        fun(2,5,6,"hello");
    }
    public static void fun(String a){
        System.out.println(a);
    }
    public static void fun(int a,int b){
        System.out.println(a+b);
    }
    public static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }
    public static void fun(int a,int b,int c,String str){
        System.out.println(a+b+c);
        System.out.println(str);
    }

}
