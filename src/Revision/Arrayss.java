package Revision;

public class Arrayss {
    public static void main(String[] args)
    {
        int[] arr={45,4,1,5,1,2,84,12,8,7,5,9};

       int ans= src(arr,12,0);
        System.out.println(ans);
        int[] arr1={1,2,3,4,5,6,7,8,9};
        Boolean anns=IsSorted(arr1,0);
        System.out.println(anns);

    }
    static boolean IsSorted(int[] arr,int index)
    {
       if(index==arr.length-1)
       {
         return true;
       }
       else
       {
           return arr[index]<arr[index+1] && IsSorted(arr,index+1);
       }
    }
    static int src(int[] arr,int target,int index)
    {
        if(arr.length==0 || index==arr.length)
        {
            return -1;
        }
        if(target==arr[index])
        {
            return index;
        }
        else
        {
            return src(arr,target,index+1);

        }
    }
}
