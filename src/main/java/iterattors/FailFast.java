package iterattors;

import java.util.ArrayList;

public class FailFast {
    public static void main(String[] args) {
        ArrayList<String>  arrList = new ArrayList<>();
        arrList.add("Paurav");
        arrList.add("Anuj");
        arrList.add("Akshay");
        arrList.add("vardhan");
        arrList.add("parag");

        for(String s :arrList)
        {
            System.out.println(s);
            if(s.equals("Akshay"))
            {
                arrList.remove(s);
            }

        }
    }
}
