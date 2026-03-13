package demo;

import java.util.Arrays;

public class Prefix {
    public static void main(String[] args) {
        String[] strs={"dog","racecar","car"};

        longestCommonPrefix(strs);
    }

    public static void longestCommonPrefix(String[] str)
    {
        Arrays.sort(str);
        int counter = 0;
        System.out.println(Arrays.toString(str));
        System.out.println(str[0]);
        System.out.println(str[str.length-1]);
        for(int i =0;i<str[0].length() && i<str[str.length-1].length();i++)
        {
            if(str[0].charAt(i) == str[str.length-1].charAt(i))
            {
                counter++;
            }
            else {
                break;
            }
        }
        System.out.println(counter);
    }
}
