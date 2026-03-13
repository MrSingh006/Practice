package org.example.leetcodePractice;

public class SortingSentence {
    public static void main(String[] args) {
        String s = "is2 sentence4 This1 a3";
        System.out.println(sortSentence(s));
    }
    public static String sortSentence(String s) {
        String[] s1 = s.split(" ");
        int index;
        String[] str = new String[s1.length];
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s1.length;i++)
        {
            index = Integer.parseInt(String.valueOf(s1[i].charAt(s1[i].length() - 1)))-1;
            str[index] = s1[i];
            str[index] = str[index].substring(0,str[index].length()-1);
        }
        for(int i =0 ; i<str.length;i++)
        {
            sb.append(str[i]);
            sb.append(" ");
        }

        return sb.toString().trim();
    }
}
