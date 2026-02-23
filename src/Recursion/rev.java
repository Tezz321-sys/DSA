package Recursion;

public class rev {
    public static void main(String[] args)
    {
        int[] arr={1,2,3,4,5,6,7,8,9};
        //rev(arr,arr.length-1);
        int ans = binary(arr,2,0,arr.length-1);
        System.out.println(ans);
    }
    public static void rev(int[] arr,int n)
    {
        if(n>=0)
        {
            System.out.println(arr[n]);
            rev(arr,n-1);
        }



    }
   public static int binary(int [] arr,int target,int start,int end)
   {
       int mid=start+(end-start)/2;
       int ans=-1;
       if(start>end)
       {
           return ans;
       }
       if(arr[mid]==target)
       {
            ans= mid;
       }
       else if (arr[mid]>target)
       {
      ans= binary(arr,target,start,mid-1) ;
       }
       else if (arr[mid]<target)
       {
         ans= binary(arr,target,mid+1,end) ;
       }

       return ans;
   }
}
