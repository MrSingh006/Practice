package collectionConversion;

import java.util.ArrayList;
import java.util.stream.Stream;

public class ArrayListToArray {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(126);
        list.add(67);
        list.add(797);
        list.add(78978);
        list.add(3453);

        Integer[] array = list.stream().toArray(Integer[]::new);
        Stream.of(array).forEach(System.out::println);
//        System.out.println(array[2]);
    }
}
