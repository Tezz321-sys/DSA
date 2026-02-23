package Binary;
import java.util.Arrays;
public class Search {
    public static void main(String[] args) {
        int[] arr={1,13,20,35,45,52,69,78};
        int target =69;
        int ans=src(arr,target);
        System.out.println(ans);
    }
    public static int src(int[] arr,int target)
    {
        int start=0;
        int end=arr.length-1;


    while(start<=end)
      {
          int mid =start+(end-start)/2;
       if(arr[mid]>target)
       {
           end=mid-1;

       }
       else if(arr[mid]<target)
          {
              start=mid+1;

          }
       else
          return mid;
      }
return -1;
    }
}
