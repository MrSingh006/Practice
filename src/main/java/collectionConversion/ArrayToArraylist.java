package collectionConversion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayToArraylist {
    public static void main(String[] args) {
        int[] arr  = {4,5,6,8,0};
        List<Integer> list = Arrays.stream(arr).boxed().toList();
        System.out.println(list);

        String[] str = {"Paurav","Anuj","Akshay"};
        List<String> list1 = Arrays.stream(str).toList();
        System.out.println(list1);
    }
}
