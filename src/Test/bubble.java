package Test;
import java.util.Arrays;
public class bubble {
    public static void main(String[] args) {

//        int[] arr={14,56,7,2,16,9,3,14,5};
        int[] arr={2, 3, 5, 7, 9, 14, 14, 16, 56};
        sort(arr);
        //System.out.println(arr.length);

        //System.out.println(Arrays.toString(arr));

    }
    public static void sort(int[] arr)
    {boolean swap =false;
        for(int i=0;i<arr.length-1;i++)
        {
            for(int j=0;j<arr.length-1-i;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swap=true;
                }
            }
            if(!swap)
            {
                System.out.println("sorted");
                System.out.println(Arrays.toString(arr));
                break;
            }
        }

    }
}
