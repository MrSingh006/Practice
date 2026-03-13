package Java8ques;

import Java8.multithreading.withLambda.Main;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.stream.Collectors;

public class EmployeeOne {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(55);
        list.add(14);
        list.add(68);
        list.add(9);
        list.add(5);
        list.add(66);

		filterExample(list);
//		mapExample(list);
//		countMethod(list);
//		sortedMethod(list);
//		minMethod(list);
//		maxMethod(list);
//		forEachMethod(list);
//		toArrayMethod(list);
//        streamOfMethod();

    }

    private static void filterExample(ArrayList<Integer> list) {
        IntPredicate p = i->i%2==0;
        List<Integer> collect = list.stream().filter(p::test).collect(Collectors.toList());
        collect.stream().forEach(System.out::println);
    }
}
