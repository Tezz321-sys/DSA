package Recursion.Subset_subsequences_strings;

import java.util.ArrayList;
import java.util.Arrays;

public class first {
    public static void main(String[] args)
    {
        //Basic string questions
        //given a string op shoulbe be no a in the output string
        //ex ip=baccad
        //o/p=bccd

        String  wd ="baaaacassd";
        System.out.println(wd.length());
        System.out.println(wd.toCharArray());

        String  sum="a"+'b';
        System.out.println(sum);
        System.out.println(basic(wd.toCharArray(),0).toCharArray());


    }
    static String basic(char[] word,int pointer)
    {
        if(pointer==word.length) {return "";}

        if(word[pointer]=='a') {return basic(word,pointer+1);}

        else { return word[pointer]+basic(word,pointer+1); }
    }
}
