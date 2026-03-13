package org.example.leetcodePractice;

import java.util.Arrays;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] strs = {"dog","racecar","car"};
        System.out.println(longestCommonPrefix(strs));
    }
    public static String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        StringBuilder sb = new StringBuilder();
        for(int i =0; i<strs[0].length() && i<strs[strs.length-1].length();i++)
        {
            if(strs[0].charAt(i)== strs[strs.length-1].charAt(i))
            {
                sb.append(strs[0].charAt(i));
            }
            else{
                break;
            }
        }
        return sb.toString();
    }
}
