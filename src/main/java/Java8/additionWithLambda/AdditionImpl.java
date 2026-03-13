package Java8.additionWithLambda;

public class AdditionImpl {
    public static void main(String[] args) {
        Addition addi = (x,y)->x+y;
        System.out.println(addi.add(5,10));
    }
}
