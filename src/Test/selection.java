package Sortings;
import java.util.Arrays;
class selection{
    public static void main(String[] args)
    {
        int[] arr={45,8,26,4,9,31,57,61,5,6};

        sort(arr);
        System.out.println(arr.length);
    }

    public static void sort(int[] arr)
    {


        for (int i = 0; i < arr.length; i++)
        {
            int count =0;
            int max=arr[0];
            for (int j = 1; j <arr.length-i ; j++)
            {
                if (max < arr[j])
                {
                    max = arr[j];
                    count=j;

                }

            }

            int temp=arr[arr.length-i-1];
            arr[count]=temp;
            arr[arr.length-i-1]=max;

            System.out.println(Arrays.toString(arr));


        }
        System.out.println(Arrays.toString(arr));



    }
}
