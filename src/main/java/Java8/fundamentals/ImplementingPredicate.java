package Java8.fundamentals;

import java.util.function.Function;
import java.util.function.Predicate;

public class ImplementingPredicate {
    public static void main(String[] args) {
        testPredicate();
        testFunction();
    }

    private static void testFunction() {
        Function<Integer,Double> f = (i)-> (double) (i*i);
        System.out.println(f.apply(10));
    }

    static void testPredicate()
    {
        Predicate<Integer> p1 = (t)-> t%2==0;
        Predicate<Integer> p2 = (i)-> i>10;

        System.out.println(p1.and(p2).test(11));
    }
}
