package Java8.multithreading.withLambda;

public class Main {
    public static void main(String[] args) {
        Runnable r = ()->{
            for(int i = 0;i<5;i++)
            {
                System.out.println("runnable method "+i);
            }
        };
        Thread t = new Thread(r);
        t.start();
        for(int i = 0;i<5;i++)
        {
            System.out.println("main method "+i);
        }
    }
}
