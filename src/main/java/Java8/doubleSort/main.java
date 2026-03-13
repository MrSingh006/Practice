package Java8.doubleSort;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class main {

    public static void main(String[] args) {
        List<Student> list  = new ArrayList<>();
        list.add(new Student("Paurav",25));
        list.add(new Student("Anuj",25));
        list.add(new Student("Akshay",24));
        list.add(new Student("Paurav",20));
        list.add(new Student("Vardhan",27));

        doSorting(list);
    }

    private static void doSorting(List<Student> list) {
        list.stream().sorted(Comparator.comparing(Student::getName).thenComparing(Student::getAge))
                .forEach(System.out::println);
    }
}
