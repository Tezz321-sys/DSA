package Recursion.Subset_subsequences_strings;
import java.util.Arrays;
public class firsst {
    public static void main(String[] args) {
        String word="aabbbscsaa";
        System.out.println(word.length());

        System.out.println(so(word.toCharArray(),0));
    }
    static String so(char[] word,int index)
    {
        if(index==word.length)
        {
            return "";
        }
       // System.out.println(word.toCharArray(0));
       if(word[index]=='a')
       {
           return so(word,index+1);
       }
       else
       {
           return word[index]+so(word,index+1);
       }
    }
}
