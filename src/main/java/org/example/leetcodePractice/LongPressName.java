package org.example.leetcodePractice;

public class LongPressName {
    public static void main(String[] args) {
        String name = "alex";
        String typed = "aaleex";
        isLongPressedName(name, typed);
    }

    public static boolean isLongPressedName(String name, String typed) {
        if(name.charAt(0) != typed.charAt(0))
        {
            return false;
        }
        int i=1;
        int j=1;
        while(i<name.length() && j<typed.length())
        {
            if(name.charAt(i) == typed.charAt(j))
            {
                i++;
                j++;
            }
            else
            {
                if (typed.charAt(j) == typed.charAt(j-1))
                {
                    j++;
                }
                else
                {
                    return false;
                }
            }
        }

        return true;
    }
}
