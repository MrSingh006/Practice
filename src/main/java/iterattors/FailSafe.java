package iterattors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class FailSafe {

    public static void main(String[] args) {

        ArrayList<String> arrList = new ArrayList<>();
        arrList.add("Paurav");
        arrList.add("Anuj");
        arrList.add("Akshay");
        arrList.add("vardhan");
        arrList.add("parag");

        Iterator<String> itr = arrList.iterator();

        while(itr.hasNext())
        {
            if(itr.next().equals("Akshay"))
            {
               itr.remove();
            }
        }
        for(String s : arrList)
        {
            System.out.println(s);
        }

    }
}