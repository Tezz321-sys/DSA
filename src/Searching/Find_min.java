package Searching;

public class Find_min {
    public static void main(String[] args) {
      int[] arr ={12,15,42,48,77,6,3,14};
      find_min(arr);
    }
    static void find_min(int[] arr)
    {
        int min=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
            }
        }
        System.out.println(min);

    }
}
