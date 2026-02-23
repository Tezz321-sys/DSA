package Revision.Binary;

public class Ceiling_n_floor {
    public static void main(String[] args)
    {
        int[] arr={2,3,4,5,9,14,16,18};
        int ans =Floor(arr,15,0,arr.length-1);
        System.out.println(ans);
        System.out.println(ceiling(arr,16,0,arr.length-1 ));
    }
    static int ceiling(int[] arr,int target,int start,int end)
    {
        int mid=start+(end-start)/2;
        if(start>end)
        {
            System.out.println("ceiling is ");
            return arr[start];
        }
        else
        {
            if(target>arr[mid])
            {
                return ceiling(arr,target,mid+1,end);
            }
            else
            {
                return ceiling(arr,target,start,mid-1);
            }
        }
    }
    static int Floor(int[] arr,int target,int start,int end)
    {
        int mid=start+(end-start)/2;
        if(target==arr[mid])
        {
            System.out.println("Element fount on index "+mid);
            return arr[mid];
        }
        if(start>end)
        {
            System.out.println("Element not found but its floor is on index "+end);
            return arr[end];
        }
        else
        {
            if(arr[mid]>target)
            {
                return Floor(arr,target,start,mid-1);
            }
            else
            {
                return Floor(arr,target,mid+1,end);
            }
        }
    }
}
