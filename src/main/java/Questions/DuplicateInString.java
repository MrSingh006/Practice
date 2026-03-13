package Questions;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class DuplicateInString {
    public static void main(String[] args) {
        String str = "swiss";
        findDuplicate(str);
        firstSingleEntry(str);
        usingLinkedHashMap(str);
    }

    private static void usingLinkedHashMap(String str) {
        char[] charArray = str.toCharArray();
        Map<Character,Integer> linkedMap = new LinkedHashMap<>();
        for(Character c : charArray)
        {
            if(linkedMap.containsKey(c))
            {
                linkedMap.put(c,linkedMap.get(c)+1);
            }
            else {
                linkedMap.put(c,1);
            }
        }
        System.out.println(linkedMap);
        Set<Map.Entry<Character, Integer>> linkedEntries = linkedMap.entrySet();
        for(Map.Entry m : linkedEntries)
        {
            if((Integer)m.getValue() == 1)
            {
                System.out.println(m);
                break;
            }
        }
    }

    private static void findDuplicate(String str) {
        Map<Character,Integer> map = new HashMap<>();
        char[] charArray = str.toCharArray();
        int count =1;
        for(Character c :charArray)
        {
            if(map.containsKey(c))
            {
                map.put(c,map.get(c)+1);
            }
            else
            {
                map.put(c,count);
            }
        }
        System.out.println(map);
        Set<Map.Entry<Character, Integer>> entries = map.entrySet();
        for(Map.Entry m : entries)
        {
            if((Integer) m.getValue()>1)
            {
                System.out.println(m);
            }
        }
    }

    private static void firstSingleEntry(String str) {
        char[] charArray = str.toCharArray();
        Map<Character,Integer> map = new HashMap<>();
        for(Character c : charArray)
        {
            if(map.containsKey(c))
            {
                map.put(c,map.get(c)+1);
            }
            else {
                map.put(c,1);
            }
        }
        System.out.println(map);
        for(Character c : charArray)
        {
            if(map.get(c)==1)
            {
                System.out.println(c);
                break;
            }
        }
    }
}
