package Test;

public class Binary {
    public static void main(String[] args) {
        int[] arr={02,10,22,36,48,57,62,79,81,97};
        int target=62;
        search(arr,target);
    }
    static void search(int[] arr,int target)
    {   int start=0;
        int end=arr.length-1;
        int mid=(arr.length-1)/2;
        while(start<=end)
        {
            mid=start+end/2;
            if(arr[mid]==target)
            {
                System.out.println(mid);
            }
          if(arr[mid]<target)
          {
              start=mid+1;

          }
          else if (arr[mid]>target)
          {
           end=mid-1;
          }

        }
        System.out.println("Not");
    }
}
