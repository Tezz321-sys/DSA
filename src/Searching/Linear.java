package Searching;

//import Arrays.Arrays;
import java.util.Arrays;

public class Linear {
    public static void main(String[] args) {
//        int[] arr= new int[5];
//        arr[0]=14;
//        arr[1]=45;
//        arr[2]=20;
//        arr[3]=5;
//        arr[4]=8;
//        System.out.println(Arrays.toString(arr));
//        int target=28;
//        LinSrc(arr,target);
        String name="pravin";
        char target='m';
       boolean ans= LinSrc(name,target);
        System.out.println(ans);
    }
    public static boolean LinSrc(String name,char target)
    {
        System.out.println(Arrays.toString(name.toCharArray()));
        for(char c:name.toCharArray())
        {
            if(c==target)
            {
                System.out.println("Found");
                return true;
            }

        }return false;


    }












    public static void LinSrc(int[] arr,int target)
    {
        int len=arr.length;
        int ans=0;
        for(int i=0;i<len;i++)
        {
            if(arr[i]==target)
            {
                 ans=i;
                break;
            }
            else ans=-1;

        }
        System.out.println(ans);
        }



}
