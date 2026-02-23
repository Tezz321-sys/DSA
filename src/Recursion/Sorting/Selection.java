
import Sortings.Sel;

import java.util.Arrays;
public class Selection {
    public static void main(String[] args)
    {
        int[] arr={4,6,7,1,2,5,9,1,3,5,8,11};
        SelSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
//    static void SelSort(int[] arr,int r,int c)
//    {
//        if(r==0)
//        {return;
//        }
//        if(c<r)
//        {
//            if(arr[c]>arr[c+1])
//            {
//                swap(arr,c,c+1);
//            }
//            SelSort(arr,r,c+1);
//        }
//        else
//        {
//            SelSort(arr,r-1,0);
//        }
//    }
    public static void SelSort(int[] arr,int r,int c)
    {
        if(r==0){return;}
       if(c>r){}
    }

    static void swap(int[] arr,int index,int index1)
    {
        int temp=arr[index];
        arr[index]=arr[index1];
        arr[index1]=temp;
    }
}
