package Sortings;
import java.util.Arrays;

class Selection{
  public static void main(String[] args) {
    int[] arr={14,45,61,4,8,45,23,15};
    sort(arr);
    System.out.println(Arrays.toString(arr));

  }
  static void sort(int[] arr)
  {
      int max=arr[0];
      for (int i = 1; i <arr.length ; i++)
      {
          for (int j = 0; j < arr.length; j++) {

          }
       if(arr[i]>arr[max])
       {

       }
      }
  }
  static void swap(int end,int max,int[] arr)
    {
       int temp=arr[max];
       arr[max]=arr[end];
       arr[end]=temp;
    }


}