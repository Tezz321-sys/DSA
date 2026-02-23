package Recursion;

public class binary {
    public static void main(String[] args)
    {
        int[] arr={1,2,3,4,5,6,7,8,9};
        int ans=Binary(arr,10,0,arr.length-1);
        System.out.println(ans);
    }
    public static int Binary(int[] arr,int target,int start,int end)
    {
        int mid=start+(end-start)/2;
        if(start>end)
        {
            return -1;
        }
        if(arr[mid]==target)
        {
            return mid;
        }
        else
            if(target>arr[mid])
            {
               // start=mid+1;
                //or
               return Binary(arr,target,mid+1,end);
            }
            else
            {
                //end=mid-1;
                //or
                return Binary(arr,target,start,mid-1);
            }
//            return Binary(arr,target,start,end);
    }
}
/*
1 2 3 4 5 6 7 8 9 10
s=0;
e=9
if(arr[mid]==t)
{
return n;
}
else if(t>arr[mid])
{
s=mid+1;
}
else
{
end=arr[mid]-1;

}

 */