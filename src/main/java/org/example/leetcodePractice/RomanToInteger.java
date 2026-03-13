package org.example.leetcodePractice;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
    public static void main(String[] args) {
        String s = "III";
        System.out.println(romanToInt(s));
    }
    public static int romanToInt(String s) {
        Map<Character,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        int sum =0;
        int i=0;
        while(i<s.length())
        {
            sum += map.get(s.charAt(i));
            if(i>=1)
            {
                if(s.charAt(i-1) == 'I' && (s.charAt(i) == 'V' || s.charAt(i) == 'X'))
                {
                    sum = sum-2;
                }
                if(s.charAt(i-1) == 'X' && (s.charAt(i) == 'L' || s.charAt(i) == 'C'))
                {
                    sum = sum-20;
                }
                if(s.charAt(i-1) == 'C' && (s.charAt(i) == 'D' || s.charAt(i) == 'M'))
                {
                    sum = sum-200;
                }
            }
            i++;
        }
        return sum;
    }
}
