package Revision;

import java.util.ArrayList;

public class Rec_srch {
    public static void main(String[] args)
    {
        int[] arr={2,3,1,4,4,5};
       ArrayList<Integer> ans=new ArrayList<>();
        System.out.println(Gettinglist(arr,4,0));
        System.out.println(FindIndexes(arr,4,0 ,ans));
    }

    static ArrayList<Integer> FindIndexes(int[] arr,int target,int index,ArrayList<Integer> ans)
    {
        if(index==arr.length)
        {
            return ans;
        }
        if(target==arr[index])
        {
            ans.add(index);
        }
       return FindIndexes(arr,target,index+1,ans);

    }
    static ArrayList<Integer> Gettinglist(int[] arr,int target,int index)
    {
        ArrayList<Integer> ans=new ArrayList<>();
        if(index==arr.length)
        {
            return ans;
        }
        if(target==arr[index])
        {
            ans.add(index);
        }
//        ArrayList<Integer> temp=Gettinglist(arr,target,index+1);
        ans.addAll(Gettinglist(arr,target,index+1));
        return ans;
    }
}
