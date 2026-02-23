package Recursion;

import java.util.ArrayList;

public class Arrays_for_srch {
    public static void main(String[] args)
    {
        int[] arr={1,4,2,3,1,6,5,4,4,9,9,4,};
        ArrayList<Integer> Alist=new ArrayList<>();
//        search(arr,4,0,Alist);
//        System.out.println(Alist);
        System.out.println(srch(arr,4,0,Alist));
    }
    public static void search(int[] arr,int target,int index,ArrayList<Integer> Alist)
    {
      if(index==arr.length)
      {
          return;
      }

      if(arr[index]==target)
          {
              Alist.add(index);

          }

      search(arr,target,index+1,Alist);


    }
    public static ArrayList<Integer> srch(int[] arr,int target,int index,ArrayList<Integer> list)
    {
        if(index==arr.length)
        {
            return list;

        }
        else
        {
           if(arr[index]==target)
           {
               list.add(index);
           }
        }
        return srch(arr,target,index+1,list);
    }






}
